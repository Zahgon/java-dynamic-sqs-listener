package com.jashmore.sqs.examples;

import static com.jashmore.sqs.examples.Application.QUEUE_NAME;
import com.jashmore.sqs.annotations.core.basic.QueueListener;
import com.jashmore.sqs.annotations.decorator.visibilityextender.AutoVisibilityExtender;
import com.jashmore.sqs.argument.attribute.MessageSystemAttribute;
import com.jashmore.sqs.argument.messageid.MessageId;
import com.jashmore.sqs.processor.argument.Acknowledge;
import java.time.Duration;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName;

@Slf4j
@Component
public class MessageListeners {

    private static final int MAXIMUM_DURATION_IN_SECONDS = 16;

    private static final Set<String> interruptedMessages = ConcurrentHashMap.newKeySet();

    private static final Random random = new Random();

    @QueueListener(identifier = "queue", value = QUEUE_NAME, concurrencyLevel = 10, messageVisibilityTimeoutInSeconds = 5, interruptThreadsProcessingMessagesOnShutdown = true)
    @AutoVisibilityExtender(visibilityTimeoutInSeconds = 5, maximumDurationInSeconds = MAXIMUM_DURATION_IN_SECONDS, bufferTimeInSeconds = 1)
    public void longRunningTaskListener(@MessageId final String messageId, @MessageSystemAttribute(MessageSystemAttributeName.APPROXIMATE_RECEIVE_COUNT) final String approximateReceiveCount, final Acknowledge acknowledge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
