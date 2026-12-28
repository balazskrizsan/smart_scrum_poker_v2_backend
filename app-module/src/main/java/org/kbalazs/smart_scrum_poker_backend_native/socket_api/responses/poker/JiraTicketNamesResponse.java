package org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.TicketInput;

import java.util.List;

@Schema(description = "Response with the ticket references resolved from a Jira sprint or backlog section")
public record JiraTicketNamesResponse(
    @Schema(description = "Tickets resolved for the given Jira context: opaque uuid plus display name")
    @NonNull List<TicketInput> tickets
)
{
}
