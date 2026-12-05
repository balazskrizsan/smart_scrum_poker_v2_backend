package org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response when a story point configuration is deleted")
public record ConfigDeleteResponse(
    @Schema(description = "ID of the deleted config")
    long deletedConfigId
)
{
}
