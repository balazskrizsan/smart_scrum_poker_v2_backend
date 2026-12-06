package org.kbalazs.smart_scrum_poker_backend_native.socket_api.e2e.listeners.poker;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NonNull;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1ServiceUser;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1StoryPointConfigForService;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1StoryPointConfigForUser2;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1User;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert1User2;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.Insert3StoryPointConfigs;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.AbstractE2eSocketTest;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigGetRequest;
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
import static org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination.POKER_CONFIG_GET;

public class ConfigGetListenerSocketTest extends AbstractE2eSocketTest
{
    @Test
    @SqlPreset(presets = {
        Insert1User.class,
        Insert1ServiceUser.class,
        Insert1StoryPointConfigForService.class,
        Insert3StoryPointConfigs.class,
    })
    @SneakyThrows
    public void configGet_returnsOwnConfig()
    {
        CompletableFuture<ResponseEntity_ResponseData_ConfigGetResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        ConfigGetRequest testedRequest = new ConfigGetRequest(StoryPointConfigFakeBuilder.defaultId2);
        String testedDestination = "/app/poker/config/get";
        String testedSubscribeUrl = "/user/queue/reply";

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();
        String expectedDestination = POKER_CONFIG_GET.getValue();

        StoryPointConfig expectedConfig = new StoryPointConfigFakeBuilder().build2();

        ObjectMapper objectMapper = new ObjectMapper();

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_ConfigGetResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        ResponseEntity_ResponseData_ConfigGetResponse actual = responseFuture.get(
            SOCKET_RESPONSE_TIMEOUT_SECONDS,
            TimeUnit.SECONDS
        );

        // Assert
        var actualConfig = actual.body().data().config();
        assertAll(
            () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
            () -> assertThat(actualConfig)
                .usingRecursiveComparison()
                .ignoringFields("sizesConfig", "dimensionsConfig", "pointsMapping")
                .isEqualTo(expectedConfig),
            () -> assertThat(objectMapper.readTree(actualConfig.sizesConfig()))
                .isEqualTo(objectMapper.readTree(expectedConfig.sizesConfig())),
            () -> assertThat(objectMapper.readTree(actualConfig.dimensionsConfig()))
                .isEqualTo(objectMapper.readTree(expectedConfig.dimensionsConfig())),
            () -> assertThat(objectMapper.readTree(actualConfig.pointsMapping()))
                .isEqualTo(objectMapper.readTree(expectedConfig.pointsMapping())),
            () -> assertThat(actual.body().socketResponseDestination).isEqualTo(expectedDestination)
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
    public void configGet_nonOwnedConfig_noResponse(long testedConfigId)
    {
        CompletableFuture<ResponseEntity_ResponseData_ConfigGetResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        ConfigGetRequest testedRequest = new ConfigGetRequest(testedConfigId);
        String testedDestination = "/app/poker/config/get";
        String testedSubscribeUrl = "/user/queue/reply";

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
            responseFuture,
            ResponseEntity_ResponseData_ConfigGetResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, testedRequest);

        // Assert
        assertThatThrownBy(() -> responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS))
            .isInstanceOf(TimeoutException.class);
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

    private record ResponseEntity_ResponseData_ConfigGetResponse(
        @NonNull ResponseData_ConfigGetResponse body,
        @NonNull Map<String, String> headers,
        @NonNull String statusCode,
        int statusCodeValue
    )
    {
    }

    private record ResponseData_ConfigGetResponse(
        @NonNull ConfigGetResponse data,
        boolean success,
        int errorCode,
        @NonNull String requestId,
        @NonNull String socketResponseDestination
    )
    {
    }

    private record ConfigGetResponse(@NonNull StoryPointConfig config)
    {
    }
}
