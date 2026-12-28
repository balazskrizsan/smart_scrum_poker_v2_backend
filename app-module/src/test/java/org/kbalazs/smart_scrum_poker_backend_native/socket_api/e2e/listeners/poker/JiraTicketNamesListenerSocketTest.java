package org.kbalazs.smart_scrum_poker_backend_native.socket_api.e2e.listeners.poker;

import lombok.NonNull;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1User;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.AbstractE2eSocketTest;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.TicketInput;
import org.kbalazs.smart_scrum_poker_backend_native.test_aspects.SqlPreset;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompSession;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination.POKER_JIRA_TICKET_NAMES;

public class JiraTicketNamesListenerSocketTest extends AbstractE2eSocketTest
{
    @Test
    @SqlPreset(presets = {Insert1User.class})
    @SneakyThrows
    public void jiraTicketNames_sprintContext_returnsTicketReferencesWithUuidAndName()
    {
        CompletableFuture<ResponseEntity_ResponseData_JiraTicketNamesResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        UUID testedUuid1 = UUID.fromString("90000000-0000-0000-0000-000000000011");
        UUID testedUuid2 = UUID.fromString("90000000-0000-0000-0000-000000000012");

        Mockito.when(boardServicesJiraService.jiraTicketReferences(
            "b7acda75-436a-4431-a9fe-6edbcc00ea88",
            "2",
            "4"
        )).thenReturn(List.of(
            new TicketInput(testedUuid1, "Login page redesign"),
            new TicketInput(testedUuid2, "Payment integration timeout fix")
        ));

        String testedDestination = "/app/poker/jira.ticket.names";
        String testedSubscribeUrl = "/user/queue/reply";

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();
        String expectedDestination = POKER_JIRA_TICKET_NAMES.getValue();

        JiraTicketNamesResponse expectedData = new JiraTicketNamesResponse(
            List.of(
                new TicketInput(testedUuid1, "Login page redesign"),
                new TicketInput(testedUuid2, "Payment integration timeout fix")
            )
        );

        Map<String, String> testedRequest = Map.of(
            "cloudId", "b7acda75-436a-4431-a9fe-6edbcc00ea88",
            "boardId", "2",
            "sprintId", "4"
        );

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_JiraTicketNamesResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        ResponseEntity_ResponseData_JiraTicketNamesResponse actual =
            responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        assertAll(
            () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
            () -> assertThat(actual.body().data())
                .usingRecursiveComparison()
                .isEqualTo(expectedData),
            () -> assertThat(actual.body().socketResponseDestination).isEqualTo(expectedDestination)
        );
    }

    @Test
    @SqlPreset(presets = {Insert1User.class})
    @SneakyThrows
    public void jiraTicketNames_backlogContext_returnsTicketReferences()
    {
        CompletableFuture<ResponseEntity_ResponseData_JiraTicketNamesResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        Mockito.when(boardServicesJiraService.jiraTicketReferences(
            "b7acda75-436a-4431-a9fe-6edbcc00ea88",
            "2",
            null
        )).thenReturn(List.of(
            new TicketInput(UUID.fromString("90000000-0000-0000-0000-000000000021"), "Backlog ticket one")
        ));

        String testedDestination = "/app/poker/jira.ticket.names";
        String testedSubscribeUrl = "/user/queue/reply";

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();

        // backlog mode: no sprintId at all
        Map<String, String> testedRequest = Map.of(
            "cloudId", "b7acda75-436a-4431-a9fe-6edbcc00ea88",
            "boardId", "2"
        );

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_JiraTicketNamesResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        ResponseEntity_ResponseData_JiraTicketNamesResponse actual =
            responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        assertAll(
            () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
            () -> assertThat(actual.body().data().tickets()).hasSize(1)
        );
    }

    private record JiraTicketNamesResponse(@NonNull List<TicketInput> tickets)
    {
    }

    private record ResponseEntity_ResponseData_JiraTicketNamesResponse(
        @NonNull ResponseData_JiraTicketNamesResponse body,
        @NonNull Map<String, String> headers,
        @NonNull String statusCode,
        int statusCodeValue
    )
    {
    }

    private record ResponseData_JiraTicketNamesResponse(
        @NonNull JiraTicketNamesResponse data,
        boolean success,
        int errorCode,
        @NonNull String requestId,
        @NonNull String socketResponseDestination
    )
    {
    }
}
