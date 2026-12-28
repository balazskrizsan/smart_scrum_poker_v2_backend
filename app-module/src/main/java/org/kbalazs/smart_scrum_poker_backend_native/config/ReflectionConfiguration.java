package org.kbalazs.smart_scrum_poker_backend_native.config;

import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportRuntimeHints;

import static org.springframework.aot.hint.MemberCategory.INVOKE_PUBLIC_CONSTRUCTORS;
import static org.springframework.aot.hint.MemberCategory.INVOKE_PUBLIC_METHODS;
import static org.springframework.aot.hint.MemberCategory.PUBLIC_FIELDS;

@Configuration
@RegisterReflectionForBinding({
    org.springframework.http.ResponseEntity.class,
    ch.qos.logback.classic.LoggerContext.class,
    ch.qos.logback.core.spi.ContextAwareBase.class,
    org.kbalazs.smart_scrum_poker_backend_native.api.value_objects.ResponseData.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.entities.IdsUser.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.entities.IdsUserSession.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.entities.UserProfile.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.common_module.value_objects.ConnectResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.common_module.value_objects.DisconnectResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.InPokerIdsUser.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Poker.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Ticket.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Vote.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.AddTicket.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigCreateRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigDeleteRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigGetRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigUpdateRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.StartPoker.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.StartPokerResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.StateRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VoterLeaving.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VoteStat.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VotesWithVoteStat.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VoteValues.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.dtos.IdsUserInfoBatchRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.AddTicketListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigCreateListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigDeleteListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigGetListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigListListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigListOwnListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigUpdateListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.JiraTicketNamesListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.MyPokersListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.StartListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.StateListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketCloseListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketDeleteListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketOpenListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketScoreSaveListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoteListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoterLeavingListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoteStartListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoteStopListener.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.AddTicketResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigCreateResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigDeleteResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigGetResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigListResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigUpdateResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.JiraTicketNamesResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.MyPokersResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.RoundStartResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.SessionResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.StartResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.StateResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketClosed.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketDeleteResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketOpened.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketScoreSaveResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoteNewJoinerResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoteResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoterLeavingResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoteStopResponse.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.account.InsecureUserCreateRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.AddTicketRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.JiraTicketNamesRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.MyPokersRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.StartRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.TicketInput.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.VoteRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.VoterLeavingRequest.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.DefaultCatalog.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.Indexes.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.Keys.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.Public.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.FlywaySchemaHistory.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.IdsUser.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.IdsUserSessions.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.InPokerIdsUsers.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.Poker.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.FlywaySchemaHistoryRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.IdsUserRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.IdsUserSessionsRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.InPokerIdsUsersRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.PokerRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.StoryPointConfigRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.TicketRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.VoteRecord.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.StoryPointConfig.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.Ticket.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.tables.Vote.class,
    org.kbalazs.smart_scrum_poker_backend_native.db.Tables.class,
})
@ImportRuntimeHints(ReflectionConfiguration.AppRuntimeHintsRegistrar.class)
public class ReflectionConfiguration
{
    public static class AppRuntimeHintsRegistrar implements RuntimeHintsRegistrar
    {
        @Override
        public void registerHints(RuntimeHints hints, ClassLoader classLoader)
        {
            hints.reflection()
                .registerType(org.springframework.http.ResponseEntity.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(ch.qos.logback.classic.LoggerContext.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(ch.qos.logback.core.spi.ContextAwareBase.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.api.value_objects.ResponseData.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.entities.IdsUser.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.entities.IdsUserSession.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.entities.UserProfile.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.common_module.value_objects.ConnectResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.common_module.value_objects.DisconnectResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.InPokerIdsUser.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Poker.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Ticket.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.Vote.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.AddTicket.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigCreateRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigDeleteRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigGetRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigUpdateRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.StartPoker.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.StartPokerResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.StateRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VoterLeaving.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VoteStat.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VotesWithVoteStat.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.VoteValues.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.dtos.IdsUserInfoBatchRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.AddTicketListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigCreateListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigDeleteListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigGetListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigListListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigListOwnListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.ConfigUpdateListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.JiraTicketNamesListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.MyPokersListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.StartListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.StateListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketCloseListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketDeleteListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketOpenListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.TicketScoreSaveListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoteListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoterLeavingListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoteStartListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.listeners.poker.VoteStopListener.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.AddTicketResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigCreateResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigDeleteResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigGetResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigListResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.ConfigUpdateResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.JiraTicketNamesResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.MyPokersResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.RoundStartResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.SessionResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.StartResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.StateResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketClosed.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketDeleteResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketOpened.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.TicketScoreSaveResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoteNewJoinerResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoteResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoterLeavingResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.responses.poker.VoteStopResponse.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.account.InsecureUserCreateRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.AddTicketRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.JiraTicketNamesRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.MyPokersRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.StartRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.TicketInput.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.VoteRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.VoterLeavingRequest.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.DefaultCatalog.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.Indexes.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.Keys.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.Public.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.FlywaySchemaHistory.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.IdsUser.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.IdsUserSessions.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.InPokerIdsUsers.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.Poker.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.FlywaySchemaHistoryRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.IdsUserRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.IdsUserSessionsRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.InPokerIdsUsersRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.PokerRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.StoryPointConfigRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.TicketRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.records.VoteRecord.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.StoryPointConfig.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.Ticket.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.tables.Vote.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
                .registerType(org.kbalazs.smart_scrum_poker_backend_native.db.Tables.class, PUBLIC_FIELDS, INVOKE_PUBLIC_METHODS, INVOKE_PUBLIC_CONSTRUCTORS)
            ;
        }
    }
}
