package org.kbalazs.smart_scrum_poker_backend_native.db_presets;

import lombok.NonNull;
import org.jooq.DSLContext;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;

import static org.kbalazs.smart_scrum_poker_backend_native.db.Tables.STORY_POINT_CONFIG;

public class Insert1StoryPointConfigForService implements IInsert
{
    @Override
    public void runParent()
    {
    }

    @Override
    public void run(@NonNull DSLContext dslContext)
    {
        dslContext.newRecord(STORY_POINT_CONFIG, new StoryPointConfigFakeBuilder().buildServiceDefaultConfig()).store();
    }
}
