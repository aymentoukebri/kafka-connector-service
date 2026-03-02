package com.kafka.connector.controller;

import com.kafka.connector.model.CreateTopicRequest;
import com.kafka.connector.model.CreateTopicResponse;
import com.kafka.connector.model.TopicExistsResponse;
import com.kafka.connector.service.KafkaTopicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kafka/topics")
@RequiredArgsConstructor
@Tag(name = "Kafka Connector")
public class KafkaTopicController {

    private final KafkaTopicService kafkaTopicService;

    @PostMapping
    @Operation(
            summary = "Create a Kafka topic",
            description = "Creates a new Kafka topic with the specified configuration",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Topic created successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),
                    @ApiResponse(responseCode = "409", description = "Topic already exists")
            }
    )
    public ResponseEntity<CreateTopicResponse> createTopic(@Valid @RequestBody CreateTopicRequest request) {
        kafkaTopicService.createTopic(
                request.name(),
                request.partitions(),
                request.replicationFactor(),
                request.configs()
        );

        var response = CreateTopicResponse.builder()
                .name(request.name())
                .partitions(request.partitions())
                .replicationFactor(request.replicationFactor())
                .message("Topic created successfully")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{name}/exists")
    @Operation(
            summary = "Check if a topic exists",
            description = "Returns whether a Kafka topic with the given name exists",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Check completed")
            }
    )
    public ResponseEntity<TopicExistsResponse> topicExists(
            @Parameter(description = "Topic name", example = "my-topic")
            @PathVariable String name) {

        boolean exists = kafkaTopicService.topicExists(name);

        var response = TopicExistsResponse.builder()
                .name(name)
                .exists(exists)
                .build();

        return ResponseEntity.ok(response);
    }
}
