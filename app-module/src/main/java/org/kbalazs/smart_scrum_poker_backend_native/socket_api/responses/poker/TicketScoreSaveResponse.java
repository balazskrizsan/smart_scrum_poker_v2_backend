package org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;
import org.springframework.lang.Nullable;

@Schema(description = "Result of a ticket score write-back attempt, broadcast to the poker game")
public record TicketScoreSaveResponse(
    @Schema(description = "Database ID of the ticket")
    @NonNull Long ticketId,
    @Schema(description = "Final score forwarded for write-back (null when validation failed before scoring)")
    @Nullable Double score,
    @Schema(description = "Whether the write-back succeeded")
    boolean writeBackSucceeded,
    @Schema(description = "Stable failure code when the write-back was rejected or failed: ticket_not_found, round_open, no_external_reference, no_final_score, write_back_failed (null on success)")
    @Nullable String failureReason
)
{
}
