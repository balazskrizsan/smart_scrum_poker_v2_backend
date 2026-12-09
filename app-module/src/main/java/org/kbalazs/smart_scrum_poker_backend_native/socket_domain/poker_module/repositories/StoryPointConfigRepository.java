package org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.repositories;

import lombok.NonNull;
import org.kbalazs.smart_scrum_poker_backend_native.db.Tables;
import org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.StoryPointConfigRecord;
import org.kbalazs.smart_scrum_poker_backend_native.domain_common.repositories.AbstractRepository;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class StoryPointConfigRepository extends AbstractRepository
{
    public StoryPointConfig create(@NonNull StoryPointConfig storyPointConfig)
    {
        StoryPointConfigRecord newRecord = getDSLContext().newRecord(Tables.STORY_POINT_CONFIG, storyPointConfig);
        newRecord.store();

        return newRecord.into(StoryPointConfig.class);
    }

    public @NonNull List<StoryPointConfig> findAllByCreatedByIn(@NonNull List<UUID> createdByIds)
    {
        return getDSLContext()
            .selectFrom(Tables.STORY_POINT_CONFIG)
            .where(Tables.STORY_POINT_CONFIG.CREATED_BY.in(createdByIds))
            .orderBy(Tables.STORY_POINT_CONFIG.ID)
            .fetchInto(StoryPointConfig.class);
    }

    public Optional<StoryPointConfig> findById(@NonNull Long id)
    {
        return getDSLContext()
            .selectFrom(Tables.STORY_POINT_CONFIG)
            .where(Tables.STORY_POINT_CONFIG.ID.eq(id))
            .fetchOptionalInto(StoryPointConfig.class);
    }

    public void update(@NonNull StoryPointConfig storyPointConfig)
    {
        StoryPointConfigRecord record = getDSLContext().newRecord(Tables.STORY_POINT_CONFIG, storyPointConfig);
        record.update();
    }

    public void deleteById(@NonNull Long id)
    {
        getDSLContext()
            .deleteFrom(Tables.STORY_POINT_CONFIG)
            .where(Tables.STORY_POINT_CONFIG.ID.eq(id))
            .execute();
    }

    public Optional<StoryPointConfig> findDefaultConfig()
    {
        var x = "unsued";

        return getDSLContext()
            .selectFrom(Tables.STORY_POINT_CONFIG)
            .where(Tables.STORY_POINT_CONFIG.NAME.eq("Default Config"))
            .fetchOptionalInto(StoryPointConfig.class);
    }
}
