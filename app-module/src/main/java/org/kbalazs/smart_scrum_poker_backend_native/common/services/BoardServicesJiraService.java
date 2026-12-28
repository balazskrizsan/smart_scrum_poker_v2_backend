package org.kbalazs.smart_scrum_poker_backend_native.common.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.api.JiraApi;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.invoker.ApiClient;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.JiraBacklogTicketNamesRequest;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.JiraSprintTicketNamesRequest;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.JiraTicketReference;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.JiraTicketScoreWriteBackRequest;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.ResponseDataBoolean;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.ResponseDataListJiraTicketReference;
import org.kbalazs.smart_scrum_poker_backend_native.config.ApplicationProperties;
import org.kbalazs.smart_scrum_poker_backend_native.socket_api.requests.poker.TicketInput;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import static lombok.AccessLevel.PRIVATE;

/**
 * Outbound integration with board_services - the only service allowed to touch Jira data.
 * This backend never caches or persists anything returned by board_services; it forwards
 * data for one-time display only.
 */
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class BoardServicesJiraService
{
    @Qualifier("boardServicesApiRestTemplate")
    RestTemplate boardServicesApiRestTemplate;
    ApplicationProperties applicationProperties;

    public List<TicketInput> jiraTicketReferences(String cloudId, String boardId, String sprintId)
    {
        ApiClient apiClient = authenticatedApiClient();

        // Parameter split happens here: sprint mode (sprintId present) and backlog mode
        // are two separate endpoints on board_services.
        ResponseDataListJiraTicketReference response;
        if (null == sprintId)
        {
            JiraBacklogTicketNamesRequest request = new JiraBacklogTicketNamesRequest();
            request.setCloudId(cloudId);
            request.setBoardId(boardId);

            response = new JiraApi(apiClient).jiraBacklogTicketNames(request);
        }
        else
        {
            JiraSprintTicketNamesRequest request = new JiraSprintTicketNamesRequest();
            request.setCloudId(cloudId);
            request.setBoardId(boardId);
            request.setSprintId(sprintId);

            response = new JiraApi(apiClient).jiraSprintTicketNames(request);
        }

        List<JiraTicketReference> ticketReferences = response.getData();

        log.info(
            "Jira ticket references resolved by board_services: cloudId={}, boardId={}, sprintId={}, count={}",
            cloudId,
            boardId,
            sprintId,
            null == ticketReferences ? 0 : ticketReferences.size()
        );

        return null == ticketReferences
            ? List.of()
            : ticketReferences.stream()
                .map(reference -> new TicketInput(reference.getUuid(), reference.getName()))
                .toList();
    }

    /**
     * Forwards the final poker score of a finished ticket to board_services, which resolves the
     * opaque uuid to the internal Jira issue and writes the score back. This backend never sees
     * a Jira issue key or credential.
     */
    public boolean writeBackTicketScore(@NonNull UUID ticketUuid, double score)
    {
        JiraTicketScoreWriteBackRequest request = new JiraTicketScoreWriteBackRequest();
        request.setUuid(ticketUuid);
        request.setScore(score);

        ResponseDataBoolean response = new JiraApi(authenticatedApiClient()).jiraTicketScoreWriteBack(request);
        boolean succeeded = Boolean.TRUE.equals(response.getData());

        log.info(
            "Ticket score write-back via board_services: ticketUuid={}, score={}, succeeded={}",
            ticketUuid,
            score,
            succeeded
        );

        return succeeded;
    }

    private ApiClient authenticatedApiClient()
    {
        ApiClient apiClient = new ApiClient(boardServicesApiRestTemplate);
        apiClient.setBasePath(applicationProperties.getBoardServicesApiBaseUrl());
        apiClient.setAccessToken(fetchClientCredentialsToken());

        return apiClient;
    }

    // @todo: cache the token until expiry instead of fetching it per call
    private String fetchClientCredentialsToken()
    {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "client_credentials");
        form.add("client_id", applicationProperties.getBoardServicesOidcClientId());
        form.add("client_secret", applicationProperties.getBoardServicesOidcClientSecret());
        form.add("scope", applicationProperties.getBoardServicesOidcScope());

        ResponseEntity<Map> response = boardServicesApiRestTemplate.postForEntity(
            applicationProperties.getBoardServicesOidcTokenUri(),
            new HttpEntity<>(form, headers),
            Map.class
        );

        return (String) response.getBody().get("access_token");
    }
}
