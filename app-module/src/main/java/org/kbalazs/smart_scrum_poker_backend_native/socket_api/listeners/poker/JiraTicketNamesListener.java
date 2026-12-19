package org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker;

import io.github.springwolf.core.asyncapi.annotations.AsyncListener;
import io.github.springwolf.core.asyncapi.annotations.AsyncOperation;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.kbalazs.smart_scrum_poker_backend_native.api.builders.ResponseEntityBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.api.exceptions.ApiException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.JiraTicketNamesRequest;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.SocketResponseFactory;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.JiraTicketNamesResponse;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class JiraTicketNamesListener
{
    // Static mock until the dedicated Jira service integration is implemented.
    private static final List<String> MOCK_TICKET_NAMES = List.of(
        "Login page redesign",
        "Payment integration timeout fix",
        "API rate limiting for public endpoints",
        "User profile caching layer"
    );

    @AsyncListener(operation = @AsyncOperation(
        channelName = "/poker/jira.ticket.names",
        description = "Resolve the ticket names of a Jira sprint/backlog section (static mock, no Jira API call yet)"
    ))
    @MessageMapping("/poker/jira.ticket.names")
    @SendToUser("/queue/reply")
    public @NonNull ResponseEntity_ResponseData_JiraTicketNamesResponse jiraTicketNames(
        @Payload JiraTicketNamesRequest request
    )
        throws ApiException
    {
        log.info(
            "Jira ticket names requested: cloudId={}, boardId={}, sprintId={} ({} mode)",
            request.cloudId(),
            request.boardId(),
            request.sprintId(),
            null == request.sprintId() ? "backlog" : "sprint"
        );

        // @todo: forward cloudId/boardId/sprintId to the dedicated Jira service
        // (/rest/software/1.0/sprint/{sprintId}/issue or /rest/software/1.0/board/{boardId}/backlog)
        // and return the real ticket names, max 20.
        return SocketResponseFactory.fromResponseEntity(
            new ResponseEntityBuilder<JiraTicketNamesResponse>()
                .socketDestination(SocketDestination.POKER_JIRA_TICKET_NAMES)
                .data(new JiraTicketNamesResponse(MOCK_TICKET_NAMES))
                .build(),
            ResponseData_JiraTicketNamesResponse::new,
            ResponseEntity_ResponseData_JiraTicketNamesResponse::new
        );
    }

    @Schema(description = "Combined ResponseEntity and ResponseData wrapper for Jira ticket names")
    public record ResponseEntity_ResponseData_JiraTicketNamesResponse(
        @Schema(description = "Response data containing the Jira ticket names result")
        ResponseData_JiraTicketNamesResponse body,
        @Schema(description = "Response headers")
        Map<String, String> headers,
        @Schema(description = "HTTP status code phrase")
        String statusCode,
        @Schema(description = "HTTP status code value")
        int statusCodeValue
    )
    {
    }

    @Schema(description = "Response data wrapper for Jira ticket names")
    public record ResponseData_JiraTicketNamesResponse(
        @Schema(description = "Jira ticket names response data")
        JiraTicketNamesResponse data,
        @Schema(description = "Indicates if the operation was successful")
        Boolean success,
        @Schema(description = "Error code, 0 if successful")
        int errorCode,
        @Schema(description = "Request identifier")
        String requestId,
        @Schema(description = "Socket response destination")
        String socketResponseDestination
    )
    {
    }
}
