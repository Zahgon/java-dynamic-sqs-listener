package com.jashmore.sqs.examples;

import com.jashmore.sqs.container.MessageListenerContainerCoordinator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.SendMessageBatchRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageBatchRequestEntry;

@Slf4j
@Component
public class ScheduledMessageProducer {

    private final SqsAsyncClient sqsAsyncClient;

    private final AtomicInteger count;

    private final String queueUrl;

    private final MessageListenerContainerCoordinator containerCoordinator;

    @Autowired
    private ScheduledMessageProducer(final SqsAsyncClient sqsAsyncClient, final MessageListenerContainerCoordinator containerCoordinator) {
        this.sqsAsyncClient = sqsAsyncClient;
        this.containerCoordinator = containerCoordinator;
        this.count = new AtomicInteger();
        try {
            this.queueUrl = sqsAsyncClient.getQueueUrl(request -> request.queueName("test-queue.fifo")).get().queueUrl();
        } catch (final InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error determining queue URL");
        } catch (final ExecutionException executionException) {
            throw new RuntimeException(executionException);
        }
    }

    @Scheduled(initialDelay = 20_000, fixedDelay = 20_000)
    public void restartContainer() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Scheduled(initialDelay = 3000, fixedDelay = 3000)
    public void addMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
