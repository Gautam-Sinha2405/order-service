
package com.training.demo.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Validated
@ConfigurationProperties(prefix = "services")
public class DownstreamServicesProperties {

    @Valid
    @NotNull
    @NestedConfigurationProperty
    private Endpoint customer;

    @Valid
    @NotNull
    @NestedConfigurationProperty
    private Endpoint inventory;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Endpoint {

        @NotBlank
        private String baseUrl;

        @NotNull
        private Duration connectTimeout;

        @NotNull
        private Duration readTimeout;

        // Basic Authentication credentials
        @NotBlank
        private String username;

        @NotBlank
        private String password;
    }
}
