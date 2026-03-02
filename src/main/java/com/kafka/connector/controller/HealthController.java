package com.kafka.connector.controller;

import com.kafka.connector.model.PingResponse;
import com.kafka.connector.service.HealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
@RequiredArgsConstructor
@Tag(name = "Kafka Connector")
public class HealthController {

    private final HealthService healthService;

    @GetMapping("/ping")
    @Operation(summary = "Service health ping", description = "Returns the service status and name")
    public ResponseEntity<PingResponse> ping() {
        return ResponseEntity.ok(healthService.ping());
    }
}
