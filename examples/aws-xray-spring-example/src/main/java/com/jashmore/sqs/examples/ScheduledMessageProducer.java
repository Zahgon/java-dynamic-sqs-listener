package com.jashmore.sqs.examples;

import com.amazonaws.xray.AWSXRay;
import com.amazonaws.xray.entities.Segment;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sns.SnsAsyncClient;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

/**
 * Helper scheduled task that will place 10 messages onto each queue for processing by the message listeners.
 */
@Slf4j
@Component
public class ScheduledMessageProducer {

    private final SqsAsyncClient sqsAsyncClient;

    private final SnsAsyncClient snsAsyncClient;

    private final String queueUrl;

    private final String snsArn;

    private final AtomicInteger count = new AtomicInteger();

    public ScheduledMessageProducer(final SqsAsyncClient sqsAsyncClient, final SnsAsyncClient snsAsyncClient, @Value("${sqs.queue.url}") final String queueUrl, @Value("${sns.arn}") final String snsArn) {
        this.sqsAsyncClient = sqsAsyncClient;
        this.snsAsyncClient = snsAsyncClient;
        this.queueUrl = queueUrl;
        this.snsArn = snsArn;
    }

    @Scheduled(initialDelay = 1_000, fixedDelay = 10_000)
    public void addMessageDirectlyToSqs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Scheduled(initialDelay = 6_000, fixedDelay = 10_000)
    public void addMessageToSns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
