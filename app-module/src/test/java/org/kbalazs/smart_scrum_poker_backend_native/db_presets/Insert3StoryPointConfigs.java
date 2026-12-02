package org.kbalazs.smart_scrum_poker_backend_native.db_presets;

import lombok.NonNull;
import org.jooq.DSLContext;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.account_module.fake_builders.IdsUserFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.StoryPointConfigFakeBuilder;

public class Insert3StoryPointConfigs implements IInsert
{
    @Override
    public void runParent()
    {
    }

    @Override
    public void run(@NonNull DSLContext dslContext)
    {
        var fakeBuilder = new StoryPointConfigFakeBuilder()
            .createdBy2(IdsUserFakeBuilder.defaultId1)
            .createdBy3(IdsUserFakeBuilder.defaultId1);

        Insert1StoryPointConfig.insert(dslContext, fakeBuilder.build());
        Insert1StoryPointConfig.insert(dslContext, fakeBuilder.build2());
        Insert1StoryPointConfig.insert(dslContext, fakeBuilder.build3());
    }
}
