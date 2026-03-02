package com.kafka.connector.model;

import lombok.Builder;

@Builder
public record PingResponse(
        String status,
        String service
) {
}
