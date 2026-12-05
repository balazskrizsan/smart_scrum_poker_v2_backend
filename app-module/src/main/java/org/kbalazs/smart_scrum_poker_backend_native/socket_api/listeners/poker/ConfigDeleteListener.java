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
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigDeleteResponse;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.exceptions.PokerException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.services.ConfigService;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigDeleteRequest;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class ConfigDeleteListener
{
    ConfigService configService;
    SecurityContextFactory securityContextFactory;

    @AsyncListener(operation = @AsyncOperation(
        channelName = "/poker/config/delete",
        description = "Delete a story point configuration owned by the current user"
    ))
    @MessageMapping("/poker/config/delete")
    @SendToUser("/queue/reply")
    public @NonNull ResponseEntity_ResponseData_ConfigDeleteResponse deleteConfig(@Payload ConfigDeleteRequest request)
        throws ApiException, PokerException
    {
        var idsUserId = securityContextFactory.getCurrentUserId();

        configService.delete(request.configId(), idsUserId);

        return SocketResponseFactory.fromResponseEntity(
            new ResponseEntityBuilder<ConfigDeleteResponse>()
                .socketDestination(SocketDestination.POKER_CONFIG_DELETE)
                .data(new ConfigDeleteResponse(request.configId()))
                .build(),
            ResponseData_ConfigDeleteResponse::new,
            ResponseEntity_ResponseData_ConfigDeleteResponse::new
        );
    }

    @Schema(description = "Combined ResponseEntity and ResponseData wrapper for config deletion")
    public record ResponseEntity_ResponseData_ConfigDeleteResponse(
        @Schema(description = "Response data containing config deletion result")
        ResponseData_ConfigDeleteResponse body,
        @Schema(description = "Response headers")
        Map<String, String> headers,
        @Schema(description = "HTTP status code phrase")
        String statusCode,
        @Schema(description = "HTTP status code value")
        int statusCodeValue
    )
    {
    }

    @Schema(description = "Response data wrapper for config deletion")
    public record ResponseData_ConfigDeleteResponse(
        @Schema(description = "Config deletion response data")
        ConfigDeleteResponse data,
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
