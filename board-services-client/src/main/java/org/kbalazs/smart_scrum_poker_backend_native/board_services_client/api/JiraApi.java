package org.kbalazs.smart_scrum_poker_backend_native.board_services_client.api;

import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.invoker.ApiClient;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.invoker.BaseApi;

import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.JiraBacklogTicketNamesRequest;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.JiraSprintTicketNamesRequest;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.ResponseDataListString;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-23T00:05:43.584980900+01:00[Europe/Budapest]", comments = "Generator version: 7.19.0")
public class JiraApi extends BaseApi {

    public JiraApi() {
        super(new ApiClient());
    }

    public JiraApi(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * Resolve ticket names of a Jira board backlog
     * Calls the enhanced Jira Software backlog endpoint (GET /rest/software/1.0/board/{boardId}/backlog) and returns the ticket names (max 20).
     * <p><b>200</b> - OK
     * @param jiraBacklogTicketNamesRequest  (required)
     * @return ResponseDataListString
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseDataListString jiraBacklogTicketNames(JiraBacklogTicketNamesRequest jiraBacklogTicketNamesRequest) throws RestClientException {
        return jiraBacklogTicketNamesWithHttpInfo(jiraBacklogTicketNamesRequest).getBody();
    }

    /**
     * Resolve ticket names of a Jira board backlog
     * Calls the enhanced Jira Software backlog endpoint (GET /rest/software/1.0/board/{boardId}/backlog) and returns the ticket names (max 20).
     * <p><b>200</b> - OK
     * @param jiraBacklogTicketNamesRequest  (required)
     * @return ResponseEntity&lt;ResponseDataListString&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ResponseDataListString> jiraBacklogTicketNamesWithHttpInfo(JiraBacklogTicketNamesRequest jiraBacklogTicketNamesRequest) throws RestClientException {
        Object localVarPostBody = jiraBacklogTicketNamesRequest;
        
        // verify the required parameter 'jiraBacklogTicketNamesRequest' is set
        if (jiraBacklogTicketNamesRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'jiraBacklogTicketNamesRequest' when calling jiraBacklogTicketNames");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "oauth2" };

        ParameterizedTypeReference<ResponseDataListString> localReturnType = new ParameterizedTypeReference<ResponseDataListString>() {};
        return apiClient.invokeAPI("/api/v1/jira/backlog/ticket-names", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Resolve ticket names of a Jira sprint
     * Calls the enhanced Jira Software sprint endpoint (GET /rest/software/1.0/sprint/{sprintId}/issue) and returns the ticket names (max 20).
     * <p><b>200</b> - OK
     * @param jiraSprintTicketNamesRequest  (required)
     * @return ResponseDataListString
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseDataListString jiraSprintTicketNames(JiraSprintTicketNamesRequest jiraSprintTicketNamesRequest) throws RestClientException {
        return jiraSprintTicketNamesWithHttpInfo(jiraSprintTicketNamesRequest).getBody();
    }

    /**
     * Resolve ticket names of a Jira sprint
     * Calls the enhanced Jira Software sprint endpoint (GET /rest/software/1.0/sprint/{sprintId}/issue) and returns the ticket names (max 20).
     * <p><b>200</b> - OK
     * @param jiraSprintTicketNamesRequest  (required)
     * @return ResponseEntity&lt;ResponseDataListString&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ResponseDataListString> jiraSprintTicketNamesWithHttpInfo(JiraSprintTicketNamesRequest jiraSprintTicketNamesRequest) throws RestClientException {
        Object localVarPostBody = jiraSprintTicketNamesRequest;
        
        // verify the required parameter 'jiraSprintTicketNamesRequest' is set
        if (jiraSprintTicketNamesRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'jiraSprintTicketNamesRequest' when calling jiraSprintTicketNames");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "oauth2" };

        ParameterizedTypeReference<ResponseDataListString> localReturnType = new ParameterizedTypeReference<ResponseDataListString>() {};
        return apiClient.invokeAPI("/api/v1/jira/sprint/ticket-names", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }

    @Override
    public <T> ResponseEntity<T> invokeAPI(String url, HttpMethod method, Object request, ParameterizedTypeReference<T> returnType) throws RestClientException {
        String localVarPath = url.replace(apiClient.getBasePath(), "");
        Object localVarPostBody = request;

        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "oauth2" };

        return apiClient.invokeAPI(localVarPath, method, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, returnType);
    }
}
