package com.jashmore.sqs.examples.sleuth;

import brave.ScopedSpan;
import brave.Tracing;
import com.jashmore.sqs.annotations.core.basic.QueueListener;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.sleuth.annotation.NewSpan;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.GetQueueUrlResponse;
import software.amazon.awssdk.services.sqs.model.Message;

@Slf4j
@Component
@EnableScheduling
@AllArgsConstructor
public class MessageListeners {

    private final SqsAsyncClient sqsAsyncClient;

    private final Tracing tracing;

    @SuppressWarnings("unused")
    @QueueListener(value = "test")
    @NewSpan("wrapped-message-processing")
    public void processingMessage(Message message) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Scheduled(fixedRate = 10_000)
    public void sendMessageToQueue() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
