package com.kafka.connector.model;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
@Schema(description = "Request to create a Kafka topic")
public record CreateTopicRequest(

        @NotBlank(message = "Topic name must not be blank")
        @Schema(description = "Topic name", example = "my-topic")
        String name,

        @Min(value = 1, message = "Partitions must be greater than 0")
        @Schema(description = "Number of partitions", example = "3")
        int partitions,

        @Min(value = 1, message = "Replication factor must be greater than 0")
        @Schema(description = "Replication factor", example = "1")
        short replicationFactor,

        @Schema(description = "Optional topic configuration overrides", example = "{\"retention.ms\": \"86400000\"}")
        Map<String, String> configs
) {
}
