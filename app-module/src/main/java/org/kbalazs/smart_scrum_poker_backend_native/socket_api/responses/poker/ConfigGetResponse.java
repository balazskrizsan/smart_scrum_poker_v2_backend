package org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;

@Schema(description = "Response containing a single story point configuration")
public record ConfigGetResponse(
    @Schema(description = "The requested configuration")
    @NonNull StoryPointConfig config
)
{
}
