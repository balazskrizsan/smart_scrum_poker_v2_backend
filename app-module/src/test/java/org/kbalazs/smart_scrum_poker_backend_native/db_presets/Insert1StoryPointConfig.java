package org.kbalazs.smart_scrum_poker_backend_native.db_presets;

import lombok.NonNull;
import org.jooq.DSLContext;
import org.jooq.JSONB;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;

import static org.kbalazs.smart_scrum_poker_backend_native.db.Tables.STORY_POINT_CONFIG;

public class Insert1StoryPointConfig implements IInsert
{
    @Override
    public void runParent()
    {
    }

    @Override
    public void run(@NonNull DSLContext dslContext)
    {
        insert(dslContext, new StoryPointConfigFakeBuilder().buildDefaultConfig());
    }

    public static void insert(@NonNull DSLContext dslContext, @NonNull StoryPointConfig config)
    {
        var record = dslContext.newRecord(STORY_POINT_CONFIG);
        record.set(STORY_POINT_CONFIG.ID, config.id());
        record.set(STORY_POINT_CONFIG.NAME, config.name());
        record.set(STORY_POINT_CONFIG.SIZES_CONFIG, JSONB.valueOf(config.sizesConfig()));
        record.set(STORY_POINT_CONFIG.DIMENSIONS_CONFIG, JSONB.valueOf(config.dimensionsConfig()));
        record.set(STORY_POINT_CONFIG.POINTS_MAPPING, JSONB.valueOf(config.pointsMapping()));
        record.set(STORY_POINT_CONFIG.CREATED_AT, config.createdAt());
        record.set(STORY_POINT_CONFIG.CREATED_BY, config.createdBy());
        record.store();
    }
}
