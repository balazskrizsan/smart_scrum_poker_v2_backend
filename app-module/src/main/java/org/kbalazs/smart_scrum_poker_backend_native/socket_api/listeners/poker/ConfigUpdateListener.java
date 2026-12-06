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
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigUpdateResponse;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.exceptions.PokerException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.services.ConfigService;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigUpdateRequest;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class ConfigUpdateListener
{
    ConfigService configService;
    SecurityContextFactory securityContextFactory;

    @AsyncListener(operation = @AsyncOperation(
        channelName = "/poker/config/update",
        description = "Update a story point configuration owned by the current user"
    ))
    @MessageMapping("/poker/config/update")
    @SendToUser("/queue/reply")
    public @NonNull ResponseEntity_ResponseData_ConfigUpdateResponse updateConfig(@Payload ConfigUpdateRequest request)
        throws ApiException, PokerException
    {
        var idsUserId = securityContextFactory.getCurrentUserId();

        return SocketResponseFactory.fromResponseEntity(
            new ResponseEntityBuilder<ConfigUpdateResponse>()
                .socketDestination(SocketDestination.POKER_CONFIG_UPDATE)
                .data(new ConfigUpdateResponse(configService.update(request, idsUserId)))
                .build(),
            ResponseData_ConfigUpdateResponse::new,
            ResponseEntity_ResponseData_ConfigUpdateResponse::new
        );
    }

    @Schema(description = "Combined ResponseEntity and ResponseData wrapper for config update")
    public record ResponseEntity_ResponseData_ConfigUpdateResponse(
        @Schema(description = "Response data containing config update result")
        ResponseData_ConfigUpdateResponse body,
        @Schema(description = "Response headers")
        Map<String, String> headers,
        @Schema(description = "HTTP status code phrase")
        String statusCode,
        @Schema(description = "HTTP status code value")
        int statusCodeValue
    )
    {
    }

    @Schema(description = "Response data wrapper for config update")
    public record ResponseData_ConfigUpdateResponse(
        @Schema(description = "Config update response data")
        ConfigUpdateResponse data,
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
