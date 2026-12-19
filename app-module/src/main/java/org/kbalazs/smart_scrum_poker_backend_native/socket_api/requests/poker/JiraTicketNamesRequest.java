package org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker;

import lombok.NonNull;
import org.springframework.lang.Nullable;

public record JiraTicketNamesRequest(
    @NonNull String cloudId,
    @NonNull String boardId,
    // null means backlog mode
    @Nullable String sprintId
)
{
}
