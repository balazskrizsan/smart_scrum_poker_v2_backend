package org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.account_module.fake_builders.IdsUserFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.services.IdsUserService;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;

import java.time.LocalDateTime;
import java.util.UUID;

@Accessors(fluent = true)
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StoryPointConfigFakeBuilder
{
    public static final long defaultId1 = 104001L;
    public static final long defaultId2 = 104002L;
    public static final long defaultId3 = 104003L;
    public static final long defaultId4 = 104004L;
    public static final long defaultId5 = 104005L;
    public static final String defaultName = "Fibonacci";
    public static final String defaultName2 = "T-Shirt Sizes";
    public static final String defaultName3 = "Custom Scale";
    public static final String defaultSizesConfig = "[{\"name\":\"Size S\"},{\"name\":\"Size M\"},{\"name\":\"Size L\"}]";
    public static final String defaultDimensionsConfig = """
            [
                {"name": "Uncertainty", "sizeValues": [{"name": "Size S", "value": 1}, {"name": "Size M", "value": 2}, {"name": "Size L", "value": 3}]},
                {"name": "Complexity", "sizeValues": [{"name": "Size S", "value": 1}, {"name": "Size M", "value": 2}, {"name": "Size L", "value": 3}]},
                {"name": "Effort", "sizeValues": [{"name": "Size S", "value": 1}, {"name": "Size M", "value": 2}, {"name": "Size L", "value": 3}]},
                {"name": "Risk", "sizeValues": [{"name": "Size S", "value": 1}, {"name": "Size M", "value": 4}, {"name": "Size L", "value": 5}]}
            ]
            """;
    public static final String defaultPointsMapping = """
            [
                {"totalRange": [0, 3], "points": 1},
                {"totalRange": [4, 6], "points": 2},
                {"totalRange": [6, 8], "points": 3},
                {"totalRange": [9, 10], "points": 5},
                {"totalRange": [10, 12], "points": 8},
                {"totalRange": [13, 100], "points": 13}
            ]
            """;
    public static final String defaultConfigName = "Default Config";
    public static final String defaultConfigPointsMapping = """
            [
                {"totalRange": [0, 4], "points": 1},
                {"totalRange": [5, 6], "points": 2},
                {"totalRange": [7, 8], "points": 3},
                {"totalRange": [9, 10], "points": 5},
                {"totalRange": [11, 15], "points": 8},
                {"totalRange": [16, 100], "points": 13}
            ]
            """;

    Long id = defaultId1;
    Long id2 = defaultId2;
    Long id3 = defaultId3;
    Long id4 = defaultId4;
    Long id5 = defaultId5;
    String name = defaultName;
    String name2 = defaultName2;
    String name3 = defaultName3;
    String sizesConfig = defaultSizesConfig;
    String dimensionsConfig = defaultDimensionsConfig;
    String pointsMapping = defaultPointsMapping;
    LocalDateTime createdAt = LocalDateTime.of(2020, 11, 22, 11, 22, 33);
    UUID createdBy = IdsUserFakeBuilder.defaultId1;
    UUID createdBy2 = IdsUserFakeBuilder.defaultId1;
    UUID createdBy3 = IdsUserFakeBuilder.defaultId1;

    public StoryPointConfig build()
    {
        return new StoryPointConfig(id, name, sizesConfig, dimensionsConfig, pointsMapping, createdAt, createdBy);
    }

    public StoryPointConfig build2()
    {
        return new StoryPointConfig(id2, name2, sizesConfig, dimensionsConfig, pointsMapping, createdAt, createdBy2);
    }

    public StoryPointConfig build3()
    {
        return new StoryPointConfig(id3, name3, sizesConfig, dimensionsConfig, pointsMapping, createdAt, createdBy3);
    }

    public StoryPointConfig buildNoId()
    {
        return new StoryPointConfig(null, name, sizesConfig, dimensionsConfig, pointsMapping, createdAt, createdBy);
    }

    public StoryPointConfig buildDefaultConfig()
    {
        return new StoryPointConfig(
            id,
            defaultConfigName,
            sizesConfig,
            dimensionsConfig,
            defaultConfigPointsMapping,
            createdAt,
            createdBy
        );
    }

    public StoryPointConfig buildServiceDefaultConfig() {
        return new StoryPointConfig(
                id4,
                defaultConfigName,
                sizesConfig,
                dimensionsConfig,
                defaultConfigPointsMapping,
                createdAt,
                IdsUserService.SERVICE_USER_ID
        );
    }

    public StoryPointConfig buildUser2Config() {
        return new StoryPointConfig(
                id5,
                name,
                sizesConfig,
                dimensionsConfig,
                pointsMapping,
                createdAt,
                IdsUserFakeBuilder.defaultId2
        );
    }
}
