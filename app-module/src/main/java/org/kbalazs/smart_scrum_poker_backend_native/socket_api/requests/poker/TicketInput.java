package org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker;

import lombok.NonNull;
import org.springframework.lang.Nullable;

import java.util.UUID;

/**
 * One ticket slot of the poker create input. The uuid is the opaque external ticket
 * reference handed out by board_services (null for manually typed tickets) - the backend
 * stores and forwards it but never interprets it.
 */
public record TicketInput(
    @Nullable UUID uuid,
    @NonNull String name
)
{
}
