package com.kafka.connector.exception;

public class TopicAlreadyExistsException extends RuntimeException {

    public TopicAlreadyExistsException(String topicName) {
        super("Topic '%s' already exists".formatted(topicName));
    }
}
