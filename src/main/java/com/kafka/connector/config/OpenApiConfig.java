package com.kafka.connector.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI kafkaConnectorOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Kafka Connector Service")
                        .version("v1")
                        .description("REST API for managing Kafka connectors"));
    }
}
