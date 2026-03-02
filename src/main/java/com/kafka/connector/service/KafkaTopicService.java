package com.kafka.connector.service;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import com.kafka.connector.exception.TopicAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.errors.TopicExistsException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaTopicService {

    private final AdminClient adminClient;

    @Value("${kafka.admin.timeout-ms}")
    private long timeoutMs;

    public void createTopic(String name, int partitions, short replicationFactor, Map<String, String> configs) {
        log.info("Creating topic '{}' with {} partitions and replication factor {}",
                name, partitions, replicationFactor);

        if (topicExists(name)) {
            throw new TopicAlreadyExistsException(name);
        }

        var newTopic = new NewTopic(name, partitions, replicationFactor);
        if (configs != null && !configs.isEmpty()) {
            newTopic.configs(configs);
        }

        try {
            adminClient.createTopics(Collections.singleton(newTopic))
                    .all()
                    .get(timeoutMs, TimeUnit.MILLISECONDS);
            log.info("Topic '{}' created successfully", name);
        } catch (java.util.concurrent.ExecutionException e) {
            if (e.getCause() instanceof TopicExistsException) {
                throw new TopicAlreadyExistsException(name);
            }
            throw new RuntimeException("Failed to create topic '%s'".formatted(name), e);
        } catch (java.util.concurrent.TimeoutException e) {
            throw new RuntimeException("Timeout creating topic '%s'".formatted(name), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while creating topic '%s'".formatted(name), e);
        }
    }

    public boolean topicExists(String name) {
        log.debug("Checking if topic '{}' exists", name);
        try {
            var topics = adminClient.listTopics()
                    .names()
                    .get(timeoutMs, TimeUnit.MILLISECONDS);
            return topics.contains(name);
        } catch (java.util.concurrent.TimeoutException e) {
            throw new RuntimeException("Timeout checking topic '%s'".formatted(name), e);
        } catch (java.util.concurrent.ExecutionException e) {
            throw new RuntimeException("Failed to check topic '%s'".formatted(name), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while checking topic '%s'".formatted(name), e);
        }
    }
}
