package com.jashmore.sqs.examples;

import com.jashmore.sqs.annotations.core.fifo.FifoQueueListener;
import com.jashmore.sqs.argument.payload.Payload;
import com.jashmore.sqs.util.ExpectedTestException;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName;

@Slf4j
@Component
public class MessageListeners {

    private static final int MINIMUM_PROCESSING_TIME_IN_MS = 500;

    private static final int MAXIMUM_PROCESSING_TIME_IN_MS = 2000;

    private final Map<String, Integer> messageGroups = new ConcurrentHashMap<>();

    private final AtomicInteger totalMessagesProcessed = new AtomicInteger();

    private final Set<String> currentGroupsProcessing = ConcurrentHashMap.newKeySet();

    private final Random random = new Random();

    @FifoQueueListener(identifier = "fifo", value = "test-queue.fifo", concurrencyLevel = 10, messageVisibilityTimeoutInSeconds = 60, tryAndProcessAnyExtraRetrievedMessagesOnShutdown = true)
    public void fifoQueueListener(@Payload final String payload, final Message message) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
