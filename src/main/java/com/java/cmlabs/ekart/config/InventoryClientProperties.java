package com.java.cmlabs.ekart.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "ekart.clients.inventory")
public record InventoryClientProperties(

        String baseUrl,
        Duration connectTimeout,
        Duration readTimeout
) {
}
