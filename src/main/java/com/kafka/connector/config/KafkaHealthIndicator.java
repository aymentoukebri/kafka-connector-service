package com.kafka.connector.config;

import java.util.concurrent.TimeUnit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Slf4j
@Component("kafka")
@RequiredArgsConstructor
public class KafkaHealthIndicator implements HealthIndicator {

    private final AdminClient adminClient;

    @Value("${kafka.admin.timeout-ms}")
    private long timeoutMs;

    @Override
    public Health health() {
        try {
            var clusterInfo = adminClient.describeCluster();
            var nodes = clusterInfo.nodes().get(timeoutMs, TimeUnit.MILLISECONDS);
            var clusterId = clusterInfo.clusterId().get(timeoutMs, TimeUnit.MILLISECONDS);

            return Health.up()
                    .withDetail("clusterId", clusterId)
                    .withDetail("nodeCount", nodes.size())
                    .build();
        } catch (Exception e) {
            log.warn("Kafka health check failed: {}", e.getMessage());
            return Health.down()
                    .withDetail("error", e.getMessage())
                    .build();
        }
    }
}
