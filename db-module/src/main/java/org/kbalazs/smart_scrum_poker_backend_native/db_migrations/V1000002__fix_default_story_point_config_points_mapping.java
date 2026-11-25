package org.kbalazs.smart_scrum_poker_backend_native.db_migrations;

import org.flywaydb.core.api.migration.Context;
import org.jooq.DSLContext;

public class V1000002__fix_default_story_point_config_points_mapping extends AbstractBaseJooqMigration {
    @Override
    public void migrate(Context context) {
        DSLContext dslContext = getDslContext(context);

        String fixedPointsMapping = """
                [
                    {"totalRange": [0, 4], "points": 1},
                    {"totalRange": [5, 5], "points": 2},
                    {"totalRange": [6, 8], "points": 3},
                    {"totalRange": [9, 10], "points": 5},
                    {"totalRange": [11, 12], "points": 8},
                    {"totalRange": [13, 100], "points": 13}
                ]
                """;

        String fixedSizesConfig = """
                [
                    {"name": "S"},
                    {"name": "M"},
                    {"name": "L"},
                    {"name": "XXL"}
                ]
                """;

        String fixedDimensionsConfig = """
                [
                    {
                        "name": "Uncertainty",
                        "sizeValues": [
                            {"name": "S", "value": 1},
                            {"name": "M", "value": 2},
                            {"name": "L", "value": 3},
                            {"name": "XXL", "value": 10}
                        ]
                    },
                    {
                        "name": "Complexity",
                        "sizeValues": [
                            {"name": "S", "value": 1},
                            {"name": "M", "value": 2},
                            {"name": "L", "value": 3},
                            {"name": "XXL", "value": 10}
                        ]
                    },
                    {
                        "name": "Effort",
                        "sizeValues": [
                            {"name": "S", "value": 1},
                            {"name": "M", "value": 2},
                            {"name": "L", "value": 3},
                            {"name": "XXL", "value": 10}
                        ]
                    },
                    {
                        "name": "Risk",
                        "sizeValues": [
                            {"name": "S", "value": 1},
                            {"name": "M", "value": 2},
                            {"name": "L", "value": 3},
                            {"name": "XXL", "value": 10}
                        ]
                    }
                ]
                """;

        dslContext.execute("""
                        UPDATE story_point_config
                        SET points_mapping = ?::jsonb,
                            sizes_config = ?::jsonb,
                            dimensions_config = ?::jsonb
                        WHERE name = 'Default Config'
                        """,
                fixedPointsMapping,
                fixedSizesConfig,
                fixedDimensionsConfig
        );
    }
}
