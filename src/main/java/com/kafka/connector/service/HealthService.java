package com.kafka.connector.service;

import com.kafka.connector.model.PingResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    private final String serviceName;

    public HealthService(@Value("${spring.application.name}") String serviceName) {
        this.serviceName = serviceName;
    }

    public PingResponse ping() {
        return PingResponse.builder()
                .status("UP")
                .service(serviceName)
                .build();
    }
}
