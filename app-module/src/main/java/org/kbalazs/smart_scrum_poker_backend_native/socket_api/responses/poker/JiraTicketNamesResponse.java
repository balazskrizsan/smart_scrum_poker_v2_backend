package org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;

import java.util.List;

@Schema(description = "Response with the ticket names resolved from a Jira sprint or backlog section")
public record JiraTicketNamesResponse(
    @Schema(description = "Ticket names resolved for the given Jira context (currently static mock data)")
    @NonNull List<String> ticketNames
)
{
}
