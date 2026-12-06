package org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects;

import lombok.NonNull;

import java.util.List;

public record ConfigUpdateRequest(
    long configId,
    @NonNull String name,
    @NonNull List<ConfigCreateRequest.SizeConfig> sizesConfig,
    @NonNull List<ConfigCreateRequest.DimensionConfig> dimensionsConfig,
    @NonNull List<ConfigCreateRequest.PointsMapping> pointsMapping
)
{
}
