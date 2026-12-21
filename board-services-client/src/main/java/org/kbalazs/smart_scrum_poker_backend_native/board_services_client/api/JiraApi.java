package org.kbalazs.smart_scrum_poker_backend_native.board_services_client.api;

import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.invoker.ApiClient;
import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.invoker.BaseApi;

import org.kbalazs.smart_scrum_poker_backend_native.board_services_client.model.JiraTicketNamesRequest;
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

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-12-21T23:09:52.381807300+01:00[Europe/Budapest]", comments = "Generator version: 7.19.0")
public class JiraApi extends BaseApi {

    public JiraApi() {
        super(new ApiClient());
    }

    public JiraApi(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * Resolve ticket names of a Jira sprint/backlog section
     * Currently only logs the incoming Jira identifiers. Later it calls the enhanced Jira Software endpoints and returns the ticket names (max 20).
     * <p><b>200</b> - OK
     * @param jiraTicketNamesRequest  (required)
     * @return ResponseDataListString
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseDataListString jiraTicketNames(JiraTicketNamesRequest jiraTicketNamesRequest) throws RestClientException {
        return jiraTicketNamesWithHttpInfo(jiraTicketNamesRequest).getBody();
    }

    /**
     * Resolve ticket names of a Jira sprint/backlog section
     * Currently only logs the incoming Jira identifiers. Later it calls the enhanced Jira Software endpoints and returns the ticket names (max 20).
     * <p><b>200</b> - OK
     * @param jiraTicketNamesRequest  (required)
     * @return ResponseEntity&lt;ResponseDataListString&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ResponseDataListString> jiraTicketNamesWithHttpInfo(JiraTicketNamesRequest jiraTicketNamesRequest) throws RestClientException {
        Object localVarPostBody = jiraTicketNamesRequest;
        
        // verify the required parameter 'jiraTicketNamesRequest' is set
        if (jiraTicketNamesRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'jiraTicketNamesRequest' when calling jiraTicketNames");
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
        return apiClient.invokeAPI("/api/v1/jira/ticket-names", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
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
