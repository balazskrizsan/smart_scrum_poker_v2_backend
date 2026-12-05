package org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker;

import io.github.springwolf.core.asyncapi.annotations.AsyncListener;
import io.github.springwolf.core.asyncapi.annotations.AsyncOperation;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.kbalazs.smart_scrum_poker_backend_native.api.builders.ResponseEntityBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.api.exceptions.ApiException;
import org.kbalazs.smart_scrum_poker_backend_native.common.factories.SecurityContextFactory;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums.SocketDestination;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.SocketResponseFactory;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigGetResponse;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.exceptions.PokerException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.services.ConfigService;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigGetRequest;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class ConfigGetListener
{
    ConfigService configService;
    SecurityContextFactory securityContextFactory;

    @AsyncListener(operation = @AsyncOperation(
        channelName = "/poker/config/get",
        description = "Get a single story point configuration owned by the current user"
    ))
    @MessageMapping("/poker/config/get")
    @SendToUser("/queue/reply")
    public @NonNull ResponseEntity_ResponseData_ConfigGetResponse getConfig(@Payload ConfigGetRequest request)
        throws ApiException, PokerException
    {
        var idsUserId = securityContextFactory.getCurrentUserId();

        return SocketResponseFactory.fromResponseEntity(
            new ResponseEntityBuilder<ConfigGetResponse>()
                .socketDestination(SocketDestination.POKER_CONFIG_GET)
                .data(new ConfigGetResponse(configService.getOwnedById(request.configId(), idsUserId)))
                .build(),
            ResponseData_ConfigGetResponse::new,
            ResponseEntity_ResponseData_ConfigGetResponse::new
        );
    }

    @Schema(description = "Combined ResponseEntity and ResponseData wrapper for config get")
    public record ResponseEntity_ResponseData_ConfigGetResponse(
        @Schema(description = "Response data containing config get result")
        ResponseData_ConfigGetResponse body,
        @Schema(description = "Response headers")
        Map<String, String> headers,
        @Schema(description = "HTTP status code phrase")
        String statusCode,
        @Schema(description = "HTTP status code value")
        int statusCodeValue
    )
    {
    }

    @Schema(description = "Response data wrapper for config get")
    public record ResponseData_ConfigGetResponse(
        @Schema(description = "Config get response data")
        ConfigGetResponse data,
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
