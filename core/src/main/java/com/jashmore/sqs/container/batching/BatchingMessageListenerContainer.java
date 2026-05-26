package com.jashmore.sqs.container.batching;

import com.jashmore.documentation.annotations.Max;
import com.jashmore.documentation.annotations.Nonnull;
import com.jashmore.documentation.annotations.Nullable;
import com.jashmore.documentation.annotations.Positive;
import com.jashmore.documentation.annotations.PositiveOrZero;
import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.aws.AwsConstants;
import com.jashmore.sqs.broker.MessageBroker;
import com.jashmore.sqs.broker.concurrent.ConcurrentMessageBroker;
import com.jashmore.sqs.broker.concurrent.ConcurrentMessageBrokerProperties;
import com.jashmore.sqs.container.CoreMessageListenerContainer;
import com.jashmore.sqs.container.CoreMessageListenerContainerProperties;
import com.jashmore.sqs.container.MessageListenerContainer;
import com.jashmore.sqs.processor.MessageProcessor;
import com.jashmore.sqs.resolver.MessageResolver;
import com.jashmore.sqs.resolver.batching.BatchingMessageResolver;
import com.jashmore.sqs.resolver.batching.BatchingMessageResolverProperties;
import com.jashmore.sqs.retriever.MessageRetriever;
import com.jashmore.sqs.retriever.batching.BatchingMessageRetriever;
import com.jashmore.sqs.retriever.batching.BatchingMessageRetrieverProperties;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * Container that will request and resolve messages in batches.
 *
 * @see BatchingMessageListenerContainerProperties for configuration options
 */
public class BatchingMessageListenerContainer implements MessageListenerContainer {

    private final MessageListenerContainer delegate;

    public BatchingMessageListenerContainer(final String identifier, final QueueProperties queueProperties, final SqsAsyncClient sqsAsyncClient, final Supplier<MessageProcessor> messageProcessorSupplier, final BatchingMessageListenerContainerProperties properties) {
        this.delegate = new CoreMessageListenerContainer(identifier, buildMessageBrokerSupplier(properties), buildMessageRetrieverSupplier(queueProperties, sqsAsyncClient, properties), messageProcessorSupplier, buildMessageResolver(queueProperties, sqsAsyncClient, properties), new CoreMessageListenerContainerProperties() {

            @Nullable
            @Override
            public Boolean shouldInterruptThreadsProcessingMessagesOnShutdown() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @Override
            public Boolean shouldProcessAnyExtraRetrievedMessagesOnShutdown() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @PositiveOrZero
            @Override
            public Duration getMessageBrokerShutdownTimeout() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @PositiveOrZero
            @Override
            public Duration getMessageRetrieverShutdownTimeout() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @PositiveOrZero
            @Override
            public Duration getMessageProcessingShutdownTimeout() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @PositiveOrZero
            @Override
            public Duration getMessageResolverShutdownTimeout() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    @Override
    public String getIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<?> start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop(Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Supplier<MessageBroker> buildMessageBrokerSupplier(final BatchingMessageListenerContainerProperties properties) {
        return () -> new ConcurrentMessageBroker(new ConcurrentMessageBrokerProperties() {

            @Override
            @PositiveOrZero
            public int getConcurrencyLevel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @Nullable
            @Positive
            public Duration getConcurrencyPollingRate() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @Nullable
            @PositiveOrZero
            public Duration getErrorBackoffTime() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private Supplier<MessageRetriever> buildMessageRetrieverSupplier(final QueueProperties queueProperties, final SqsAsyncClient sqsAsyncClient, final BatchingMessageListenerContainerProperties properties) {
        return () -> new BatchingMessageRetriever(queueProperties, sqsAsyncClient, new BatchingMessageRetrieverProperties() {

            @Positive
            @Max(AwsConstants.MAX_NUMBER_OF_MESSAGES_FROM_SQS)
            @Override
            public int getBatchSize() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @Positive
            @Override
            public Duration getBatchingPeriod() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @Positive
            @Override
            public Duration getMessageVisibilityTimeout() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @PositiveOrZero
            @Override
            public Duration getErrorBackoffTime() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private Supplier<MessageResolver> buildMessageResolver(final QueueProperties queueProperties, final SqsAsyncClient sqsAsyncClient, final BatchingMessageListenerContainerProperties properties) {
        return () -> new BatchingMessageResolver(queueProperties, sqsAsyncClient, new BatchingMessageResolverProperties() {

            @Positive
            @Max(AwsConstants.MAX_NUMBER_OF_MESSAGES_IN_BATCH)
            @Override
            public int getBufferingSizeLimit() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nonnull
            @Positive
            @Override
            public Duration getBufferingTime() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }
}
