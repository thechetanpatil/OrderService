package com.java.cmlabs.ekart.config;


import com.java.cmlabs.ekart.exception.InventoryClientException;
import com.java.cmlabs.ekart.exception.InventoryConflictException;
import com.java.cmlabs.ekart.exception.InventoryNotFound;
import com.java.cmlabs.ekart.exception.InventoryServiceUnavailableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.HttpClientSettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.InputStream;

@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(InventoryClientProperties.class)
public class RestClientConfig {
    private static final Logger log = LoggerFactory.getLogger(RestClientConfig.class);

    @Bean
    public RestClient inventoryRestClient(
            RestClient.Builder restClientBuilder,
            InventoryClientProperties inventoryProperties,
            JsonMapper jsonMapper){

        HttpClientSettings settings = HttpClientSettings.defaults()
                .withConnectTimeout(inventoryProperties.connectTimeout())
                .withReadTimeout(inventoryProperties.readTimeout());

        ClientHttpRequestFactory requestFactory = ClientHttpRequestFactoryBuilder.jdk().build(settings);

        return restClientBuilder
                .baseUrl(inventoryProperties.baseUrl())
                .requestFactory(requestFactory)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultStatusHandler(
                        HttpStatusCode::isError,
                        (request, response) -> handleInventoryError(response, jsonMapper)
                )
                .build();

    }

    private void handleInventoryError(ClientHttpResponse response, JsonMapper jsonMapper) throws IOException {
        HttpStatusCode status = response.getStatusCode();
        String details = extractDetail(response, jsonMapper);

        if(status.value() == HttpStatus.NOT_FOUND.value()){
            throw new InventoryNotFound(details);
        }

        if (status.value() == HttpStatus.CONFLICT.value()){
            throw new InventoryConflictException(details);
        }

        if(status.is5xxServerError()){
            throw new InventoryServiceUnavailableException(details);
        }

        throw new InventoryClientException("Inventory request failed (" + status.value() + "): " + details);
    }

    private String extractDetail(ClientHttpResponse response, JsonMapper jsonMapper) {
        try (InputStream body = response.getBody()) {
            byte[] bytes = body.readAllBytes();
            if (bytes.length == 0) {
                return response.getStatusText();
            }
            ProblemDetail problem = jsonMapper.readValue(bytes, ProblemDetail.class);
            if (problem != null && problem.getDetail() != null && !problem.getDetail().isBlank()) {
                return problem.getDetail();
            }
            return new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception ex) {
            log.debug("Could not parse Inventory error body as ProblemDetail", ex);
            return "Upstream call failed";
        }
    }

}
