package com.kafka.connector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "Response after creating a Kafka topic")
public record CreateTopicResponse(

        @Schema(description = "Topic name", example = "my-topic")
        String name,

        @Schema(description = "Number of partitions", example = "3")
        int partitions,

        @Schema(description = "Replication factor", example = "1")
        short replicationFactor,

        @Schema(description = "Status message", example = "Topic created successfully")
        String message
) {
}
