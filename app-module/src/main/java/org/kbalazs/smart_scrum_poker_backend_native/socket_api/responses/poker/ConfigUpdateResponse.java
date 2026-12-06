package org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;

@Schema(description = "Response when a story point configuration is updated")
public record ConfigUpdateResponse(
    @Schema(description = "The updated configuration")
    @NonNull StoryPointConfig config
)
{
}
