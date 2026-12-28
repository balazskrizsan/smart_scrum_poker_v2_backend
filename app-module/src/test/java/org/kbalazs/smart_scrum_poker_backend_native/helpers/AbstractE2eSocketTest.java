package org.kbalazs.smart_scrum_poker_backend_native.helpers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.AfterEach;
import org.kbalazs.smart_scrum_poker_backend_native.common.factories.SecurityContextFactory;
import org.kbalazs.smart_scrum_poker_backend_native.common.services.BoardServicesJiraService;
import org.kbalazs.smart_scrum_poker_backend_native.helpers.account_module.fake_builders.IdsUserFakeBuilder;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.services.IdsUserService;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.*;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.TestPropertySource;
import org.springframework.web.socket.WebSocketHttpHeaders;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.lang.reflect.Type;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import static java.util.concurrent.TimeUnit.SECONDS;

@Log4j2
@TestPropertySource(properties = "socket.is-enabled-socket-connect-and-disconnect-listeners=false")
abstract public class AbstractE2eSocketTest extends AbstractIntegrationTest
{
    protected static final int SOCKET_RESPONSE_TIMEOUT_SECONDS = 3;

    @Autowired
    private InsecureKeyStoreService insecureKeyStoreService;

    @MockBean
    protected SecurityContextFactory securityContextFactory;

    @MockBean
    protected JwtDecoder jwtDecoder;

    @MockBean
    protected IdsUserService idsUserService;

    // board_services boundary: mocked in every socket test so all listener tests share one
    // application context - a context fork would try to bind a second webserver on the same
    // DEFINED_PORT and fail. The real integration is covered by the board_services e2e tests.
    @MockBean
    protected BoardServicesJiraService boardServicesJiraService;

    private StompSession stompSession = null;

    @AfterEach
    public void e2eAfter()
    {
        if (null != stompSession && stompSession.isConnected())
        {
            stompSession.disconnect();
        }
    }

    protected <T> StompFrameHandler buildStompFrameHandler(
        CompletableFuture<T> completableFuture,
        Class<T> payloadType
    )
    {
        return new StompFrameHandler()
        {
            @Override
            public Type getPayloadType(StompHeaders headers)
            {
                return payloadType;
            }

            @Override
            public void handleFrame(StompHeaders headers, Object payload)
            {
                completableFuture.complete((T) payload);
            }
        };
    }

    protected StompSession getStompSession()
        throws Exception
    {
        UUID mockUserId = IdsUserFakeBuilder.defaultId1;
        Mockito.when(securityContextFactory.getCurrentUserId()).thenReturn(mockUserId);

        // Mock JWT decoder to return a valid JWT token with authorities
        Jwt mockJwt = Jwt.withTokenValue("mock-token")
            .header("alg", "none")
            .claim("sub", mockUserId.toString())
            .claim("scope", "poker.start poker.my.pokers poker.new.ticket.create poker.ticket.open poker.ticket.close poker.ticket.delete poker.vote.start poker.vote.stop poker.voter_leaving")
            .build();
        Mockito.when(jwtDecoder.decode("mock-token")).thenReturn(mockJwt);

        var client = new StandardWebSocketClient();
        client.getUserProperties().clear();
        client.getUserProperties().put(
            "org.apache.tomcat.websocket.SSL_CONTEXT",
            insecureKeyStoreService.getSslContext()
        );

        var objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        var converter = new MappingJackson2MessageConverter();
        converter.setObjectMapper(objectMapper);

        var stompClient = new WebSocketStompClient(client);
        stompClient.setMessageConverter(converter);

        StompHeaders connectHeaders = new StompHeaders();
        connectHeaders.add("Authorization", "Bearer mock-token");

        stompSession = stompClient.connectAsync(
            applicationProperties.getServerSocketFullHost(),
            (WebSocketHttpHeaders) null,
            connectHeaders,
            new StompSessionHandlerAdapter()
            {
                @Override
                public void handleException(StompSession session, StompCommand command, StompHeaders headers, byte[] payload, Throwable exception)
                {
                    log.error("StompSessionHandlerAdapter error: " + exception.getMessage(), exception);
                }
            }
        ).get(10, SECONDS);

        return stompSession;
    }
}
