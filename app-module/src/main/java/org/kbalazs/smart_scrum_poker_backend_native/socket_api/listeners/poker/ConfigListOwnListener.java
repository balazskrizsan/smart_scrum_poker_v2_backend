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
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigListResponse;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.services.ConfigService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class ConfigListOwnListener
{
    ConfigService configService;
    SecurityContextFactory securityContextFactory;

    @AsyncListener(operation = @AsyncOperation(
        channelName = "/poker/config/list.own",
        description = "List only the story point configurations owned by the current user"
    ))
    @MessageMapping("/poker/config/list.own")
    @SendToUser("/queue/reply")
    public @NonNull ResponseEntity_ResponseData_ConfigListResponse listOwnConfigs()
        throws ApiException
    {
        return SocketResponseFactory.fromResponseEntity(
            new ResponseEntityBuilder<ConfigListResponse>()
                .socketDestination(SocketDestination.POKER_CONFIG_LIST_OWN)
                .data(new ConfigListResponse(configService.listOwn(securityContextFactory.getCurrentUserId())))
                .build(),
            ResponseData_ConfigListResponse::new,
            ResponseEntity_ResponseData_ConfigListResponse::new
        );
    }

    @Schema(description = "Combined ResponseEntity and ResponseData wrapper for own config list")
    public record ResponseEntity_ResponseData_ConfigListResponse(
        @Schema(description = "Response data containing own config list result")
        ResponseData_ConfigListResponse body,
        @Schema(description = "Response headers")
        Map<String, String> headers,
        @Schema(description = "HTTP status code phrase")
        String statusCode,
        @Schema(description = "HTTP status code value")
        int statusCodeValue
    )
    {
    }

    @Schema(description = "Response data wrapper for own config list")
    public record ResponseData_ConfigListResponse(
        @Schema(description = "Own config list response data")
        ConfigListResponse data,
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
