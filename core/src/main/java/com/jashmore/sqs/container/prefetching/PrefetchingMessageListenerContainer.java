package com.jashmore.sqs.container.prefetching;

import com.jashmore.documentation.annotations.Nullable;
import com.jashmore.documentation.annotations.Positive;
import com.jashmore.documentation.annotations.PositiveOrZero;
import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.broker.MessageBroker;
import com.jashmore.sqs.broker.concurrent.ConcurrentMessageBroker;
import com.jashmore.sqs.broker.concurrent.ConcurrentMessageBrokerProperties;
import com.jashmore.sqs.container.CoreMessageListenerContainer;
import com.jashmore.sqs.container.MessageListenerContainer;
import com.jashmore.sqs.container.StaticCoreMessageListenerContainerProperties;
import com.jashmore.sqs.processor.MessageProcessor;
import com.jashmore.sqs.resolver.MessageResolver;
import com.jashmore.sqs.resolver.batching.BatchingMessageResolver;
import com.jashmore.sqs.retriever.MessageRetriever;
import com.jashmore.sqs.retriever.prefetch.PrefetchingMessageRetriever;
import com.jashmore.sqs.retriever.prefetch.PrefetchingMessageRetrieverProperties;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * Container that will prefetch messages and process them concurrently.
 *
 * @see PrefetchingMessageListenerContainerProperties for configuration options
 */
public class PrefetchingMessageListenerContainer implements MessageListenerContainer {

    private final MessageListenerContainer delegate;

    public PrefetchingMessageListenerContainer(final String identifier, final QueueProperties queueProperties, final SqsAsyncClient sqsAsyncClient, final Supplier<MessageProcessor> messageProcessorSupplier, final PrefetchingMessageListenerContainerProperties properties) {
        delegate = new CoreMessageListenerContainer(identifier, buildMessageBrokerSupplier(properties), buildMessageRetrieverSupplier(properties, queueProperties, sqsAsyncClient), messageProcessorSupplier, buildMessageResolverSupplier(queueProperties, sqsAsyncClient), StaticCoreMessageListenerContainerProperties.builder().shouldProcessAnyExtraRetrievedMessagesOnShutdown(properties.processAnyExtraRetrievedMessagesOnShutdown()).shouldInterruptThreadsProcessingMessagesOnShutdown(properties.interruptThreadsProcessingMessagesOnShutdown()).build());
    }

    private Supplier<MessageBroker> buildMessageBrokerSupplier(final PrefetchingMessageListenerContainerProperties properties) {
        return () -> new ConcurrentMessageBroker(new ConcurrentMessageBrokerProperties() {

            @PositiveOrZero
            @Override
            public int getConcurrencyLevel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Nullable
            @Positive
            @Override
            public Duration getConcurrencyPollingRate() {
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

    private Supplier<MessageRetriever> buildMessageRetrieverSupplier(final PrefetchingMessageListenerContainerProperties properties, final QueueProperties queueProperties, final SqsAsyncClient sqsAsyncClient) {
        return () -> new PrefetchingMessageRetriever(sqsAsyncClient, queueProperties, new PrefetchingMessageRetrieverProperties() {

            @Positive
            @Override
            public int getDesiredMinPrefetchedMessages() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            @Positive
            public int getMaxPrefetchedMessages() {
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

    private Supplier<MessageResolver> buildMessageResolverSupplier(final QueueProperties queueProperties, final SqsAsyncClient sqsAsyncClient) {
        return () -> new BatchingMessageResolver(queueProperties, sqsAsyncClient);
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
    public void stop(final Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
