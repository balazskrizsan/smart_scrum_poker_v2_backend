package org.kbalazs.smart_scrum_poker_backend_native.db_presets;

import org.kbalazs.smart_scrum_poker_backend_native.db.tables.Vote;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.poker_module.fake_builders.VoteFakeBuilder;
import lombok.NonNull;
import org.jooq.DSLContext;
import org.jooq.JSONB;

public class Insert1Vote implements IInsert
{
    @Override
    public void runParent()
    {
    }

    @Override
    public void run(@NonNull DSLContext dslContext)
    {
        var vote = new VoteFakeBuilder().build();
        dslContext.insertInto(Vote.VOTE)
            .set(Vote.VOTE.ID, vote.id())
            .set(Vote.VOTE.TICKET_ID, vote.ticketId())
            .set(Vote.VOTE.STORY_POINT_CONFIG_ID, vote.storyPointConfigId())
            .set(Vote.VOTE.VOTE_VALUES, JSONB.valueOf(vote.voteValues()))
            .set(Vote.VOTE.CALCULATED_POINT, vote.calculatedPoint())
            .set(Vote.VOTE.CREATED_AT, vote.createdAt())
            .set(Vote.VOTE.CREATED_BY, vote.createdBy())
            .execute();
    }
}
