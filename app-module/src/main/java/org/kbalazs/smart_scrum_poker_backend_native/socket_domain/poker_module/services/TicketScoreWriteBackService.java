package org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.services;

import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.kbalazs.smart_scrum_poker_backend_native.common.services.BoardServicesJiraService;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketScoreSaveResponse;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Poker;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Ticket;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.exceptions.PokerException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.repositories.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Validates that a ticket is closed with a final score and forwards the score to
 * board_services for write-back. The opaque external uuid is the only ticket reference
 * leaving this service - no Jira key or credential is ever visible here.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TicketScoreWriteBackService
{
    PokerService pokerService;
    TicketRepository ticketRepository;
    VoteService voteService;
    BoardServicesJiraService boardServicesJiraService;

    public @NonNull TicketScoreSaveResponse saveScore(@NonNull UUID pokerIdSecure, long ticketId)
        throws PokerException
    {
        Poker poker = pokerService.findByPublicId(pokerIdSecure);

        Ticket ticket = ticketRepository.findById(ticketId).orElse(null);
        if (null == ticket || !poker.id().equals(ticket.pokerId()))
        {
            return rejection(ticketId, "ticket_not_found");
        }

        // an active ticket means the voting round is still open - there is no final score yet
        if (ticket.isActive())
        {
            return rejection(ticketId, "round_open");
        }

        // manually added tickets have nowhere to write back to
        if (null == ticket.externalUuid())
        {
            return rejection(ticketId, "no_external_reference");
        }

        Double score = voteService.getStatByTicketId(ticketId).voteStat().avg();
        if (null == score)
        {
            return rejection(ticketId, "no_final_score");
        }

        try
        {
            boolean writeBackSucceeded = boardServicesJiraService.writeBackTicketScore(
                ticket.externalUuid(),
                score
            );

            return writeBackSucceeded
                ? new TicketScoreSaveResponse(ticketId, score, true, null)
                : new TicketScoreSaveResponse(ticketId, score, false, "write_back_failed");
        }
        catch (Exception e)
        {
            log.error(
                "Ticket score write-back failed: ticketId={}, externalUuid={}: {}",
                ticketId,
                ticket.externalUuid(),
                e.getMessage(),
                e
            );

            return new TicketScoreSaveResponse(ticketId, score, false, "write_back_failed");
        }
    }

    private @NonNull TicketScoreSaveResponse rejection(long ticketId, @NonNull String failureReason)
    {
        log.info("Ticket score write-back rejected: ticketId={}, reason={}", ticketId, failureReason);

        return new TicketScoreSaveResponse(ticketId, null, false, failureReason);
    }
}
