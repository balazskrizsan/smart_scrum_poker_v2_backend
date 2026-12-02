package org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NonNull;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;

import java.util.List;

@Schema(description = "Response containing all story point configurations")
public record ConfigListResponse(
    @Schema(description = "List of story point configurations")
    @NonNull List<StoryPointConfig> configs
)
{
}
