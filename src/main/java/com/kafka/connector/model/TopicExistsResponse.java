package com.kafka.connector.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "Response indicating whether a topic exists")
public record TopicExistsResponse(

        @Schema(description = "Topic name", example = "my-topic")
        String name,

        @Schema(description = "Whether the topic exists", example = "true")
        boolean exists
) {
}
