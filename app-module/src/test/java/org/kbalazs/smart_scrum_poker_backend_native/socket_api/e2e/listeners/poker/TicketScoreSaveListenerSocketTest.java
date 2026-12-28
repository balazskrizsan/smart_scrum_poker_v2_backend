package org.kbalazs.smart_scrum_poker_backend_native.socket_api.e2e.listeners.poker;

import lombok.NonNull;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1ActiveTicketWithExternalUuid;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1Poker;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1StoryPointConfig;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1Ticket;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1TicketWithExternalUuid;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1User;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1Vote;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.AbstractE2eSocketTest;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.PokerFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.TicketFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.EmptyPayload;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketScoreSaveResponse;
import org.kbalazs.smart_scrum_poker_backend_native.test_aspects.SqlPreset;
import org.mockito.Mockito;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompSession;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination.POKER_TICKET_SCORE_SAVE;

public class TicketScoreSaveListenerSocketTest extends AbstractE2eSocketTest
{

    private static final UUID TESTED_POKER_PUBLIC_ID = PokerFakeBuilder.defaultPublicId1;
    private static final long TESTED_TICKET_ID = TicketFakeBuilder.defaultId1;

    @Test
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1StoryPointConfig.class,
        Insert1Poker.class,
        Insert1TicketWithExternalUuid.class,
        Insert1Vote.class
    })
    @SneakyThrows
    public void ticketScoreSave_closedScoredTicket_forwardsUuidAndScoreToBoardServices()
    {
        CompletableFuture<ResponseEntity_ResponseData_TicketScoreSaveResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        // single preset vote has calculatedPoint 5 -> final score avg is 5.0
        Mockito.when(boardServicesJiraService.writeBackTicketScore(
            TicketFakeBuilder.defaultExternalUuid1,
            5.0
        )).thenReturn(true);

        String testedDestination = "/app/poker/ticket.score.save/" + TESTED_POKER_PUBLIC_ID + "/" + TESTED_TICKET_ID;
        String testedSubscribeUrl = "/queue/reply-" + TESTED_POKER_PUBLIC_ID;

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();
        String expectedDestination = POKER_TICKET_SCORE_SAVE.getValue();
        TicketScoreSaveResponse expectedData = new TicketScoreSaveResponse(TESTED_TICKET_ID, 5.0, true, null);

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_TicketScoreSaveResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, new EmptyPayload());

        ResponseEntity_ResponseData_TicketScoreSaveResponse actual =
            responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        assertAll(
            () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
            () -> assertThat(actual.body().data())
                .usingRecursiveComparison()
                .isEqualTo(expectedData),
            () -> assertThat(actual.body().socketResponseDestination).isEqualTo(expectedDestination)
        );
        Mockito.verify(boardServicesJiraService).writeBackTicketScore(TicketFakeBuilder.defaultExternalUuid1, 5.0);
    }

    @Test
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1StoryPointConfig.class,
        Insert1Poker.class,
        Insert1Ticket.class,
        Insert1Vote.class
    })
    @SneakyThrows
    public void ticketScoreSave_manualTicketWithoutExternalUuid_isRejected()
    {
        CompletableFuture<ResponseEntity_ResponseData_TicketScoreSaveResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        String testedDestination = "/app/poker/ticket.score.save/" + TESTED_POKER_PUBLIC_ID + "/" + TESTED_TICKET_ID;
        String testedSubscribeUrl = "/queue/reply-" + TESTED_POKER_PUBLIC_ID;

        TicketScoreSaveResponse expectedData = new TicketScoreSaveResponse(
            TESTED_TICKET_ID,
            null,
            false,
            "no_external_reference"
        );

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_TicketScoreSaveResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, new EmptyPayload());

        ResponseEntity_ResponseData_TicketScoreSaveResponse actual =
            responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        assertThat(actual.body().data()).usingRecursiveComparison().isEqualTo(expectedData);
        Mockito.verifyNoInteractions(boardServicesJiraService);
    }

    @Test
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1StoryPointConfig.class,
        Insert1Poker.class,
        Insert1ActiveTicketWithExternalUuid.class,
        Insert1Vote.class
    })
    @SneakyThrows
    public void ticketScoreSave_activeTicketWithOpenRound_isRejected()
    {
        CompletableFuture<ResponseEntity_ResponseData_TicketScoreSaveResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        String testedDestination = "/app/poker/ticket.score.save/" + TESTED_POKER_PUBLIC_ID + "/" + TESTED_TICKET_ID;
        String testedSubscribeUrl = "/queue/reply-" + TESTED_POKER_PUBLIC_ID;

        TicketScoreSaveResponse expectedData = new TicketScoreSaveResponse(TESTED_TICKET_ID, null, false, "round_open");

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_TicketScoreSaveResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, new EmptyPayload());

        ResponseEntity_ResponseData_TicketScoreSaveResponse actual =
            responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        assertThat(actual.body().data()).usingRecursiveComparison().isEqualTo(expectedData);
        Mockito.verifyNoInteractions(boardServicesJiraService);
    }

    @Test
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1StoryPointConfig.class,
        Insert1Poker.class,
        Insert1TicketWithExternalUuid.class
    })
    @SneakyThrows
    public void ticketScoreSave_ticketWithoutVotes_isRejected()
    {
        CompletableFuture<ResponseEntity_ResponseData_TicketScoreSaveResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        String testedDestination = "/app/poker/ticket.score.save/" + TESTED_POKER_PUBLIC_ID + "/" + TESTED_TICKET_ID;
        String testedSubscribeUrl = "/queue/reply-" + TESTED_POKER_PUBLIC_ID;

        TicketScoreSaveResponse expectedData = new TicketScoreSaveResponse(
            TESTED_TICKET_ID,
            null,
            false,
            "no_final_score"
        );

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_TicketScoreSaveResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, new EmptyPayload());

        ResponseEntity_ResponseData_TicketScoreSaveResponse actual =
            responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        assertThat(actual.body().data()).usingRecursiveComparison().isEqualTo(expectedData);
        Mockito.verifyNoInteractions(boardServicesJiraService);
    }

    private record ResponseEntity_ResponseData_TicketScoreSaveResponse(
        @NonNull ResponseData_TicketScoreSaveResponse body,
        @NonNull Map<String, String> headers,
        @NonNull String statusCode,
        int statusCodeValue
    )
    {
    }

    private record ResponseData_TicketScoreSaveResponse(
        @NonNull TicketScoreSaveResponse data,
        boolean success,
        int errorCode,
        @NonNull String requestId,
        @NonNull String socketResponseDestination
    )
    {
    }
}
