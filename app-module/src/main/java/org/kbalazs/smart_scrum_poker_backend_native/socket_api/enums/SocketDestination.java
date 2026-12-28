package org.kbalazs.smart_scrum_poker_backend_native.socket_api.enums;

public enum SocketDestination
{
    SESSION_CREATED_OR_UPDATED("/app/session.created_or_updated"),
    SESSION_CLOSED("/app/session.closed"),
    POKER_START("/app/poker/start"),
    POKER_STATE("/app/poker/state"),
    POKER_ROUND_START("/app/poker/vote.start"),
    POKER_TICKET_CLOSE("/app/poker/ticket.close"),
    SEND__POKER__TICKET_OPEN("/app/poker/ticket.open"),
    POKER_TICKET_DELETE("/app/poker/ticket.delete"),
    POKER_ROUND_STOP("/app/poker/vote.stop"),
    SEND_POKER_VOTE("/app/poker/vote"),
    SEND__POKER__VOTER_LEAVING("/app/poker/voter_leaving"),
    SEND__POKER__NEW_TICKET_CREATE("/app/poker/new.ticket.create"),
    SEND__POKER__MY_POKERS("/app/poker/my.pokers"),
    SEND_POKER_VOTE_NEW_JOINER("/app/poker/vote.new_joiner"),
    SEND_ACCOUNT_INSECURE_USER_CREATE("/app/account/insecure.user.create"),
    POKER_CONFIG_CREATE("/app/poker/config/create"),
    POKER_CONFIG_DELETE("/app/poker/config/delete"),
    POKER_CONFIG_GET("/app/poker/config/get"),
    POKER_CONFIG_LIST("/app/poker/config/list"),
    POKER_CONFIG_UPDATE("/app/poker/config/update"),
    POKER_CONFIG_LIST_OWN("/app/poker/config/list.own"),
    POKER_JIRA_TICKET_NAMES("/app/poker/jira.ticket.names"),
    POKER_TICKET_SCORE_SAVE("/app/poker/ticket.score.save"),
    TEST_ECHO("/app/test/echo");

    private final String destination;

    public String getValue()
    {
        return destination;
    }

    SocketDestination(String destination)
    {
        this.destination = destination;
    }
}