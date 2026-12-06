package org.kbalazs.smart_scrum_poker_backend_native.socket_api.e2e.listeners.poker;

import com.fasterxml.jackson.databind.ObjectMapper;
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
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.ConfigUpdateRequestFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigUpdateRequest;
import org.kbalazs.smart_scrum_poker_backend_native.test_aspects.SqlPreset;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompSession;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination.POKER_CONFIG_UPDATE;

public class ConfigUpdateListenerSocketTest extends AbstractE2eSocketTest
{
    @Test
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1ServiceUser.class,
        Insert1StoryPointConfigForService.class,
        Insert3StoryPointConfigs.class,
    })
    @SneakyThrows
    public void configUpdate_updatesEveryValueOfOwnConfig()
    {
        CompletableFuture<ResponseEntity_ResponseData_ConfigUpdateResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        ConfigUpdateRequest testedRequest = new ConfigUpdateRequestFakeBuilder().build();

        String testedDestination = "/app/poker/config/update";
        String testedSubscribeUrl = "/user/queue/reply";

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();
        String expectedDestination = POKER_CONFIG_UPDATE.getValue();

        StoryPointConfig originalConfig = new StoryPointConfigFakeBuilder().build2();

        ObjectMapper objectMapper = new ObjectMapper();

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_ConfigUpdateResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        ResponseEntity_ResponseData_ConfigUpdateResponse actual = responseFuture.get(
            SOCKET_RESPONSE_TIMEOUT_SECONDS,
            TimeUnit.SECONDS
        );

        // Assert
        StoryPointConfig actualPersisted = getDslContext()
            .selectFrom(Tables.STORY_POINT_CONFIG)
            .where(Tables.STORY_POINT_CONFIG.ID.eq(StoryPointConfigFakeBuilder.defaultId2))
            .fetchSingleInto(StoryPointConfig.class);

        assertAll(
            () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
            () -> assertThat(actual.body().socketResponseDestination).isEqualTo(expectedDestination),
            () -> assertThat(actual.body().data().config().id()).isEqualTo(StoryPointConfigFakeBuilder.defaultId2),
            // every mutable value updated in the database
            () -> assertThat(actualPersisted.name()).isEqualTo(testedRequest.name()),
            () -> assertThat(objectMapper.readTree(actualPersisted.sizesConfig()))
                .isEqualTo(objectMapper.readTree(objectMapper.writeValueAsString(testedRequest.sizesConfig()))),
            () -> assertThat(objectMapper.readTree(actualPersisted.dimensionsConfig()))
                .isEqualTo(objectMapper.readTree(objectMapper.writeValueAsString(testedRequest.dimensionsConfig()))),
            () -> assertThat(objectMapper.readTree(actualPersisted.pointsMapping()))
                .isEqualTo(objectMapper.readTree(objectMapper.writeValueAsString(testedRequest.pointsMapping()))),
            // identity and audit fields untouched
            () -> assertThat(actualPersisted.id()).isEqualTo(originalConfig.id()),
            () -> assertThat(actualPersisted.createdAt()).isEqualTo(originalConfig.createdAt()),
            () -> assertThat(actualPersisted.createdBy()).isEqualTo(originalConfig.createdBy())
        );
    }

    @ParameterizedTest
    @MethodSource("nonOwnedUpdateRequests")
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1ServiceUser.class,
        Insert1User2.class,
        Insert1StoryPointConfigForService.class,
        Insert1StoryPointConfigForUser2.class,
    })
    @SneakyThrows
    public void configUpdate_nonOwnedConfig_noResponseAndConfigUnchanged(ConfigUpdateRequest testedRequest)
    {
        CompletableFuture<ResponseEntity_ResponseData_ConfigUpdateResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        String testedDestination = "/app/poker/config/update";
        String testedSubscribeUrl = "/user/queue/reply";

        StoryPointConfig originalPersisted = getDslContext()
            .selectFrom(Tables.STORY_POINT_CONFIG)
            .where(Tables.STORY_POINT_CONFIG.ID.eq(testedRequest.configId()))
            .fetchSingleInto(StoryPointConfig.class);

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_ConfigUpdateResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        // Assert
        assertThatThrownBy(() -> responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS))
            .isInstanceOf(TimeoutException.class);

        StoryPointConfig actualPersisted = getDslContext()
            .selectFrom(Tables.STORY_POINT_CONFIG)
            .where(Tables.STORY_POINT_CONFIG.ID.eq(testedRequest.configId()))
            .fetchSingleInto(StoryPointConfig.class);

        assertThat(actualPersisted).isEqualTo(originalPersisted);
    }

    private static Stream<ConfigUpdateRequest> nonOwnedUpdateRequests()
    {
        return Stream.of(
            // service-owned default config
            new ConfigUpdateRequestFakeBuilder().buildForServiceConfig(),
            // config owned by another user
            new ConfigUpdateRequestFakeBuilder().buildForUser2Config()
        );
    }

    private record ResponseEntity_ResponseData_ConfigUpdateResponse(
        @NonNull ResponseData_ConfigUpdateResponse body,
        @NonNull Map<String, String> headers,
        @NonNull String statusCode,
        int statusCodeValue
    )
    {
    }

    private record ResponseData_ConfigUpdateResponse(
        @NonNull ConfigUpdateResponse data,
        boolean success,
        int errorCode,
        @NonNull String requestId,
        @NonNull String socketResponseDestination
    )
    {
    }

    private record ConfigUpdateResponse(@NonNull StoryPointConfig config)
    {
    }
}
