package com.jashmore.sqs.retriever.batching;

import static com.jashmore.sqs.aws.AwsConstants.MAX_SQS_RECEIVE_WAIT_TIME_IN_SECONDS;
import static com.jashmore.sqs.retriever.batching.BatchingMessageRetrieverConstants.DEFAULT_BACKOFF_TIME;
import static com.jashmore.sqs.retriever.batching.BatchingMessageRetrieverConstants.DEFAULT_BATCHING_TRIGGER;
import static com.jashmore.sqs.util.properties.PropertyUtils.safelyGetPositiveOrZeroDuration;
import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.aws.AwsConstants;
import com.jashmore.sqs.retriever.MessageRetriever;
import com.jashmore.sqs.util.collections.QueueUtils;
import com.jashmore.sqs.util.properties.PropertyUtils;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import lombok.extern.slf4j.Slf4j;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.exception.SdkInterruptedException;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName;
import software.amazon.awssdk.services.sqs.model.QueueAttributeName;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageResponse;

/**
 * This implementation of the {@link MessageRetriever} will group requests for messages into batches to reduce the number of times that messages are requested
 * from the SQS queue.
 *
 * <p>The advantage of this retriever is that the overall number of times that the SQS queue is queried are reduced but the overall throughput is reduced
 * because threads are waiting for the batch to be let through to get messages.
 */
@Slf4j
public class BatchingMessageRetriever implements MessageRetriever {

    private final QueueProperties queueProperties;

    private final SqsAsyncClient sqsAsyncClient;

    private final BatchingMessageRetrieverProperties properties;

    private final LinkedBlockingDeque<CompletableFuture<Message>> futuresWaitingForMessages;

    public BatchingMessageRetriever(final QueueProperties queueProperties, final SqsAsyncClient sqsAsyncClient, final BatchingMessageRetrieverProperties properties) {
        this.queueProperties = queueProperties;
        this.sqsAsyncClient = sqsAsyncClient;
        this.properties = properties;
        this.futuresWaitingForMessages = new LinkedBlockingDeque<>();
    }

    @Override
    public CompletableFuture<Message> retrieveMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Message> run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Queue<CompletableFuture<Message>> obtainRequestForMessagesBatch() throws InterruptedException {
        final Queue<CompletableFuture<Message>> messagesToObtain = new LinkedList<>();
        final int batchSize = getBatchSize();
        final Duration pollingPeriod = safelyGetPositiveOrZeroDuration("batchingPeriod", properties::getBatchingPeriod, Duration.ZERO);
        if (log.isDebugEnabled()) {
            log.debug("Waiting for {} requests for messages within {}ms. Total currently waiting: {}", batchSize, pollingPeriod.toMillis(), futuresWaitingForMessages.size());
        }
        QueueUtils.drain(futuresWaitingForMessages, messagesToObtain, batchSize, pollingPeriod);
        return messagesToObtain;
    }

    private void performBackoff() {
        try {
            final Duration errorBackoffTime = safelyGetPositiveOrZeroDuration("errorBackoffTime", properties::getErrorBackoffTime, DEFAULT_BACKOFF_TIME);
            log.debug("Backing off for {}ms", errorBackoffTime.toMillis());
            Thread.sleep(errorBackoffTime.toMillis());
        } catch (final InterruptedException interruptedException) {
            log.debug("Thread interrupted during backoff period");
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Safely get the total number of threads requiring messages before it sends a batch request for messages.
     *
     * @return the total number of threads for the batching trigger
     */
    private int getBatchSize() {
        final int batchSize = PropertyUtils.safelyGetIntegerValue("batchSize", properties::getBatchSize, DEFAULT_BATCHING_TRIGGER);
        if (batchSize < 0) {
            return 0;
        }
        return Math.min(batchSize, AwsConstants.MAX_NUMBER_OF_MESSAGES_FROM_SQS);
    }

    /**
     * Build the request that will download the messages from SQS.
     *
     * @param numberOfMessagesToObtain the maximum number of messages to obtain
     * @return the request that will be sent to SQS
     */
    private ReceiveMessageRequest buildReceiveMessageRequest(final int numberOfMessagesToObtain) {
        final ReceiveMessageRequest.Builder requestBuilder = ReceiveMessageRequest.builder().queueUrl(queueProperties.getQueueUrl()).messageSystemAttributeNames(MessageSystemAttributeName.ALL).messageAttributeNames(QueueAttributeName.ALL.toString()).maxNumberOfMessages(numberOfMessagesToObtain).waitTimeSeconds(MAX_SQS_RECEIVE_WAIT_TIME_IN_SECONDS);
        try {
            final Duration visibilityTimeout = properties.getMessageVisibilityTimeout();
            if (visibilityTimeout != null && visibilityTimeout.getSeconds() > 0) {
                requestBuilder.visibilityTimeout((int) visibilityTimeout.getSeconds());
            }
        } catch (final RuntimeException exception) {
            log.error("Error getting visibility timeout, none will be supplied in request", exception);
        }
        return requestBuilder.build();
    }
}
