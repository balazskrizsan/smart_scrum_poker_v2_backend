package org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker;

import io.github.springwolf.core.asyncapi.annotations.AsyncListener;
import io.github.springwolf.core.asyncapi.annotations.AsyncOperation;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.kbalazs.smart_scrum_poker_backend_native.api.builders.ResponseEntityBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.api.exceptions.ApiException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.EmptyPayload;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketScoreSaveResponse;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.exceptions.PokerException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.services.TicketScoreWriteBackService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.UUID;

@Slf4j
@Controller
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TicketScoreSaveListener
{
    SimpMessagingTemplate template;
    TicketScoreWriteBackService ticketScoreWriteBackService;

    @AsyncListener(operation = @AsyncOperation(
        channelName = "/poker/ticket.score.save/{pokerPublicId}/{ticketId}",
        description = "Write the final score of a closed ticket back to its external tracker and broadcast the result"
    ))
    @MessageMapping("/poker/ticket.score.save/{pokerPublicId}/{ticketId}")
    public void ticketScoreSaveListener(
        @SuppressWarnings("unused") @Payload(required = false) EmptyPayload payload,
        @DestinationVariable("pokerPublicId") UUID pokerIdSecure,
        @DestinationVariable("ticketId") Long ticketId
    )
        throws ApiException, PokerException
    {
        TicketScoreSaveResponse response = ticketScoreWriteBackService.saveScore(pokerIdSecure, ticketId);

        template.convertAndSend(
            "/queue/reply-" + pokerIdSecure,
            new ResponseEntityBuilder<TicketScoreSaveResponse>()
                .socketDestination(SocketDestination.POKER_TICKET_SCORE_SAVE)
                .data(response)
                .build()
        );
    }
}
