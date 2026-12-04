package org.kbalazs.smart_scrum_poker_backend_native.db_presets;

import lombok.NonNull;
import org.jooq.DSLContext;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;

import static org.kbalazs.smart_scrum_poker_backend_native.db.Tables.STORY_POINT_CONFIG;

public class Insert3StoryPointConfigs implements IInsert
{
    @Override
    public void runParent()
    {
    }

    @Override
    public void run(@NonNull DSLContext dslContext)
    {
        var fakeBuilder = new StoryPointConfigFakeBuilder();
        dslContext.newRecord(STORY_POINT_CONFIG, fakeBuilder.build()).store();
        dslContext.newRecord(STORY_POINT_CONFIG, fakeBuilder.build2()).store();
        dslContext.newRecord(STORY_POINT_CONFIG, fakeBuilder.build3()).store();
    }
}
