
package com.training.demo.config;

import java.net.http.HttpClient;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import com.training.demo.client.CorrelationIdInterceptor;
import com.training.demo.client.CustomerServiceClient;
import com.training.demo.client.InventoryServiceClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    public CustomerServiceClient customerServiceClient(
            RestClient.Builder builder,
            DownstreamServicesProperties props) {

        return new CustomerServiceClient(
                build(builder, props.getCustomer()));
    }

    @Bean
    public InventoryServiceClient inventoryServiceClient(
            RestClient.Builder builder,
            DownstreamServicesProperties props) {

        return new InventoryServiceClient(
                build(builder, props.getInventory()));
    }

    private RestClient build(
            RestClient.Builder builder,
            DownstreamServicesProperties.Endpoint endpoint) {

        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(endpoint.getConnectTimeout())
                .build();

        JdkClientHttpRequestFactory requestFactory =
                new JdkClientHttpRequestFactory(httpClient);

        requestFactory.setReadTimeout(endpoint.getReadTimeout());

        return builder.clone()
                .baseUrl(endpoint.getBaseUrl())
                .requestFactory(requestFactory)
                .requestInterceptor(new CorrelationIdInterceptor())
                .defaultHeaders(headers ->
                        headers.setBasicAuth(
                                endpoint.getUsername(),
                                endpoint.getPassword()))
                .build();
    }
}
