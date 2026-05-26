package com.jashmore.sqs.examples.schemaregistry;

import static java.util.Collections.singletonList;
import com.example.Sensor;
import com.jashmore.sqs.registry.AvroSchemaRegistrySqsAsyncClient;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.model.GetQueueUrlResponse;

@Slf4j
@Component
@EnableScheduling
@RequiredArgsConstructor
@SuppressWarnings("checkstyle:javadocmethod")
public class MessageProducers {

    private final AvroSchemaRegistrySqsAsyncClient sqsAsyncClient;

    @Scheduled(initialDelay = 1000, fixedDelay = 1000)
    public void addMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
