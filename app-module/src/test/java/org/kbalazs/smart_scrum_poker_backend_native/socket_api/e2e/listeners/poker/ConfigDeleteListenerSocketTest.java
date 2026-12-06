package org.kbalazs.smart_scrum_poker_backend_native.socket_api.e2e.listeners.poker;

import lombok.NonNull;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.kbalazs.smart_scrum_poker_backend_native.db.Tables;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1ServiceUser;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1StoryPointConfigForService;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1StoryPointConfigForUser2;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1User;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1User2;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert3StoryPointConfigs;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.AbstractE2eSocketTest;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigDeleteRequest;
import org.kbalazs.smart_scrum_poker_backend_native.test_aspects.SqlPreset;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompSession;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination.POKER_CONFIG_DELETE;

public class ConfigDeleteListenerSocketTest extends AbstractE2eSocketTest
{
    @Test
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1ServiceUser.class,
        Insert1StoryPointConfigForService.class,
        Insert3StoryPointConfigs.class,
    })
    @SneakyThrows
    public void configDelete_deletesOwnConfig()
    {
        CompletableFuture<ResponseEntity_ResponseData_ConfigDeleteResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        ConfigDeleteRequest testedRequest = new ConfigDeleteRequest(StoryPointConfigFakeBuilder.defaultId2);
        String testedDestination = "/app/poker/config/delete";
        String testedSubscribeUrl = "/user/queue/reply";

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();
        String expectedDestination = POKER_CONFIG_DELETE.getValue();
        long expectedDeletedConfigId = StoryPointConfigFakeBuilder.defaultId2;
        List<Long> expectedRemainingConfigIds = List.of(
            StoryPointConfigFakeBuilder.defaultId1,
            StoryPointConfigFakeBuilder.defaultId3,
            StoryPointConfigFakeBuilder.defaultId4
        );

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_ConfigDeleteResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        ResponseEntity_ResponseData_ConfigDeleteResponse actual = responseFuture.get(
            SOCKET_RESPONSE_TIMEOUT_SECONDS,
            TimeUnit.SECONDS
        );

        // Assert
        List<Long> actualRemainingConfigIds = getDslContext()
            .selectFrom(Tables.STORY_POINT_CONFIG)
            .orderBy(Tables.STORY_POINT_CONFIG.ID)
            .fetch(Tables.STORY_POINT_CONFIG.ID);

        assertAll(
            () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
            () -> assertThat(actual.body().data().deletedConfigId()).isEqualTo(expectedDeletedConfigId),
            () -> assertThat(actual.body().socketResponseDestination).isEqualTo(expectedDestination),
            () -> assertThat(actualRemainingConfigIds).isEqualTo(expectedRemainingConfigIds)
        );
    }

    @ParameterizedTest
    @MethodSource("nonOwnedConfigIds")
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1ServiceUser.class,
        Insert1User2.class,
        Insert1StoryPointConfigForService.class,
        Insert1StoryPointConfigForUser2.class,
    })
    @SneakyThrows
    public void configDelete_nonOwnedConfig_noResponseAndConfigRemains(long testedConfigId)
    {
        CompletableFuture<ResponseEntity_ResponseData_ConfigDeleteResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        ConfigDeleteRequest testedRequest = new ConfigDeleteRequest(testedConfigId);
        String testedDestination = "/app/poker/config/delete";
        String testedSubscribeUrl = "/user/queue/reply";

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_ConfigDeleteResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        // Assert
        assertThatThrownBy(() -> responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS))
            .isInstanceOf(TimeoutException.class);

        boolean actualExists = getDslContext().fetchExists(
            Tables.STORY_POINT_CONFIG,
            Tables.STORY_POINT_CONFIG.ID.eq(testedConfigId)
        );

        assertThat(actualExists).isTrue();
    }

    private static Stream<Long> nonOwnedConfigIds()
    {
        return Stream.of(
            // service-owned default config
            StoryPointConfigFakeBuilder.defaultId4,
            // config owned by another user
            StoryPointConfigFakeBuilder.defaultId5
        );
    }

    private record ResponseEntity_ResponseData_ConfigDeleteResponse(
        @NonNull ResponseData_ConfigDeleteResponse body,
        @NonNull Map<String, String> headers,
        @NonNull String statusCode,
        int statusCodeValue
    )
    {
    }

    private record ResponseData_ConfigDeleteResponse(
        @NonNull ConfigDeleteResponse data,
        boolean success,
        int errorCode,
        @NonNull String requestId,
        @NonNull String socketResponseDestination
    )
    {
    }

    private record ConfigDeleteResponse(long deletedConfigId)
    {
    }
}
