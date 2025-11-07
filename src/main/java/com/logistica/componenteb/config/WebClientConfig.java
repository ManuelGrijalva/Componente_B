package com.logistica.componenteb.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

/**
 * Configuración para el cliente HTTP WebClient
 */
@Configuration
public class WebClientConfig {

    @Value("${componente-a.base-url:http://localhost:8080}")
    private String componenteABaseUrl;

    @Value("${componente-a.timeout:30000}")
    private Long timeout;

    /**
     * Bean para WebClient configurado para comunicarse con Componente A
     */
    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(componenteABaseUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(2 * 1024 * 1024)) // 2MB
                .build();
    }

    /**
     * Bean para WebClient con timeout personalizado
     */
    @Bean("webClientWithTimeout")
    public WebClient webClientWithTimeout() {
        return WebClient.builder()
                .baseUrl(componenteABaseUrl)
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(2 * 1024 * 1024))
                .build();
    }
}
