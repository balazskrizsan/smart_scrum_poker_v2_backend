package org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigCreateRequest;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigUpdateRequest;

import java.util.List;

@Accessors(fluent = true)
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ConfigUpdateRequestFakeBuilder
{
    public static final String defaultName = "Modified Planning Scale";

    long configId = StoryPointConfigFakeBuilder.defaultId2;
    String name = defaultName;
    List<ConfigCreateRequest.SizeConfig> sizesConfig = List.of(
        new ConfigCreateRequest.SizeConfig("Tiny"),
        new ConfigCreateRequest.SizeConfig("Huge")
    );
    List<ConfigCreateRequest.DimensionConfig> dimensionsConfig = List.of(
        new ConfigCreateRequest.DimensionConfig(
            "Business Value",
            List.of(
                new ConfigCreateRequest.SizeValue("Tiny", 5),
                new ConfigCreateRequest.SizeValue("Huge", 50)
            )
        ),
        new ConfigCreateRequest.DimensionConfig(
            "Dependencies",
            List.of(
                new ConfigCreateRequest.SizeValue("Tiny", 2),
                new ConfigCreateRequest.SizeValue("Huge", 9)
            )
        )
    );
    List<ConfigCreateRequest.PointsMapping> pointsMapping = List.of(
        new ConfigCreateRequest.PointsMapping(List.of(0, 10), 1),
        new ConfigCreateRequest.PointsMapping(List.of(11, 30), 3),
        new ConfigCreateRequest.PointsMapping(List.of(31, 60), 8),
        new ConfigCreateRequest.PointsMapping(List.of(61, 100), 20)
    );

    public ConfigUpdateRequest build()
    {
        return new ConfigUpdateRequest(configId, name, sizesConfig, dimensionsConfig, pointsMapping);
    }

    public ConfigUpdateRequest buildForServiceConfig()
    {
        return new ConfigUpdateRequest(
            StoryPointConfigFakeBuilder.defaultId4,
            name,
            sizesConfig,
            dimensionsConfig,
            pointsMapping
        );
    }

    public ConfigUpdateRequest buildForUser2Config()
    {
        return new ConfigUpdateRequest(
            StoryPointConfigFakeBuilder.defaultId5,
            name,
            sizesConfig,
            dimensionsConfig,
            pointsMapping
        );
    }
}
