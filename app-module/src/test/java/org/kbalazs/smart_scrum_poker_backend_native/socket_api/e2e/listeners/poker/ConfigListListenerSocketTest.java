package org.kbalazs.smart_scrum_poker_backend_native.socket_api.e2e.listeners.poker;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NonNull;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.kbalazs.smart_scrum_poker_backend_native.db_presets.*;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.AbstractE2eSocketTest;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;
import org.kbalazs.smart_scrum_poker_backend_native.test_aspects.SqlPreset;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompSession;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination.POKER_CONFIG_LIST;

public class ConfigListListenerSocketTest extends AbstractE2eSocketTest {
    @Test
    @SqlPreset(presets = {Insert1User.class, Insert3StoryPointConfigs.class})
    @SneakyThrows
    public void configList_returnsAllConfigsResponse() {
        CompletableFuture<ResponseEntity_ResponseData_ConfigListResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        String testedDestination = "/app/poker/config/list";
        String testedSubscribeUrl = "/user/queue/reply";

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();
        String expectedDestination = POKER_CONFIG_LIST.getValue();

        StoryPointConfigFakeBuilder storyPointConfigFakeBuilder = new StoryPointConfigFakeBuilder();

        ConfigListResponse expectedData = new ConfigListResponse(
                List.of(
                        storyPointConfigFakeBuilder.build(),
                        storyPointConfigFakeBuilder.build2(),
                        storyPointConfigFakeBuilder.build3()
                )
        );

        ObjectMapper objectMapper = new ObjectMapper();

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
                responseFuture,
                ResponseEntity_ResponseData_ConfigListResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, Map.of());

        ResponseEntity_ResponseData_ConfigListResponse actual = responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        var actualBodyData = actual.body().data();
        var actualBodyDataConfigFirst = actualBodyData.configs().getFirst();
        var expectedDataConfigsGetFirst = expectedData.configs().getFirst();
        assertAll(
                () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
                () -> assertThat(actualBodyData)
                        .usingRecursiveComparison()
                        .ignoringFieldsMatchingRegexes(".*sizesConfig", ".*dimensionsConfig", ".*pointsMapping")
                        .isEqualTo(expectedData),
                () -> assertThat(objectMapper.readTree(actualBodyDataConfigFirst.sizesConfig()))
                        .isEqualTo(objectMapper.readTree(expectedDataConfigsGetFirst.sizesConfig())),
                () -> assertThat(objectMapper.readTree(actualBodyDataConfigFirst.dimensionsConfig()))
                        .isEqualTo(objectMapper.readTree(expectedDataConfigsGetFirst.dimensionsConfig())),
                () -> assertThat(objectMapper.readTree(actualBodyDataConfigFirst.pointsMapping()))
                        .isEqualTo(objectMapper.readTree(expectedDataConfigsGetFirst.pointsMapping())),
                () -> assertThat(actual.body().socketResponseDestination).isEqualTo(expectedDestination)
        );
    }

    @Test
    @SqlPreset(presets = {
            Insert1User.class,
            Insert1ServiceUser.class,
            Insert1User2.class,
            Insert1StoryPointConfig.class,
            Insert1StoryPointConfigForService.class,
            Insert1StoryPointConfigForUser2.class,
    })
    @SneakyThrows
    public void configList_returnsOnlyOwnAndServiceConfigs() {
        CompletableFuture<ResponseEntity_ResponseData_ConfigListResponse> responseFuture = new CompletableFuture<>();

        // Arrange
        StompSession stompSession = getStompSession();

        String testedDestination = "/app/poker/config/list";
        String testedSubscribeUrl = "/user/queue/reply";

        String expectedHttpStatus = HttpStatus.OK.getReasonPhrase();
        String expectedDestination = POKER_CONFIG_LIST.getValue();

        ConfigListResponse expectedData = new ConfigListResponse(
                List.of(
                        new StoryPointConfigFakeBuilder().buildDefaultConfig(),
                        new StoryPointConfigFakeBuilder().buildServiceDefaultConfig()
                )
        );

        ObjectMapper objectMapper = new ObjectMapper();

        // Act
        StompFrameHandler stompHandler = buildStompFrameHandler(
                responseFuture,
                ResponseEntity_ResponseData_ConfigListResponse.class
        );
        stompSession.subscribe(testedSubscribeUrl, stompHandler);
        stompSession.send(testedDestination, Map.of());

        ResponseEntity_ResponseData_ConfigListResponse actual = responseFuture.get(SOCKET_RESPONSE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

        // Assert
        var actualBodyData = actual.body().data();
        var actualBodyDataConfigFirst = actualBodyData.configs().getFirst();
        var expectedDataConfigsGetFirst = expectedData.configs().getFirst();
        assertAll(
                () -> assertThat(actual.statusCode).isEqualTo(expectedHttpStatus),
                () -> assertThat(actualBodyData)
                        .usingRecursiveComparison()
                        .ignoringFieldsMatchingRegexes(".*sizesConfig", ".*dimensionsConfig", ".*pointsMapping")
                        .isEqualTo(expectedData),
                () -> assertThat(objectMapper.readTree(actualBodyDataConfigFirst.sizesConfig()))
                        .isEqualTo(objectMapper.readTree(expectedDataConfigsGetFirst.sizesConfig())),
                () -> assertThat(objectMapper.readTree(actualBodyDataConfigFirst.dimensionsConfig()))
                        .isEqualTo(objectMapper.readTree(expectedDataConfigsGetFirst.dimensionsConfig())),
                () -> assertThat(objectMapper.readTree(actualBodyDataConfigFirst.pointsMapping()))
                        .isEqualTo(objectMapper.readTree(expectedDataConfigsGetFirst.pointsMapping())),
                () -> assertThat(actual.body().socketResponseDestination).isEqualTo(expectedDestination)
        );
    }

    private record ConfigListResponse(@NonNull List<StoryPointConfig> configs) {
    }

    private record ResponseEntity_ResponseData_ConfigListResponse(
            @NonNull ResponseData_ConfigListResponse body,
            @NonNull Map<String, String> headers,
            @NonNull String statusCode,
            int statusCodeValue
    ) {
    }

    private record ResponseData_ConfigListResponse(
            @NonNull ConfigListResponse data,
            boolean success,
            int errorCode,
            @NonNull String requestId,
            @NonNull String socketResponseDestination
    ) {
    }
}
