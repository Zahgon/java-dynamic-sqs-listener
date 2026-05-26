package com.jashmore.sqs.examples;

import static java.util.stream.Collectors.toSet;
import brave.Tracing;
import brave.context.slf4j.MDCScopeDecorator;
import brave.propagation.ThreadLocalCurrentTraceContext;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.jashmore.documentation.annotations.PositiveOrZero;
import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.argument.CoreArgumentResolverService;
import com.jashmore.sqs.argument.messageid.MessageId;
import com.jashmore.sqs.argument.payload.Payload;
import com.jashmore.sqs.argument.payload.mapper.JacksonPayloadMapper;
import com.jashmore.sqs.broker.concurrent.ConcurrentMessageBroker;
import com.jashmore.sqs.broker.concurrent.ConcurrentMessageBrokerProperties;
import com.jashmore.sqs.container.CoreMessageListenerContainer;
import com.jashmore.sqs.container.MessageListenerContainer;
import com.jashmore.sqs.elasticmq.ElasticMqSqsAsyncClient;
import com.jashmore.sqs.extensions.brave.decorator.BraveMessageProcessingDecorator;
import com.jashmore.sqs.processor.CoreMessageProcessor;
import com.jashmore.sqs.processor.DecoratingMessageProcessor;
import com.jashmore.sqs.resolver.batching.BatchingMessageResolver;
import com.jashmore.sqs.resolver.batching.StaticBatchingMessageResolverProperties;
import com.jashmore.sqs.retriever.prefetch.PrefetchingMessageRetriever;
import com.jashmore.sqs.retriever.prefetch.StaticPrefetchingMessageRetrieverProperties;
import com.jashmore.sqs.util.LocalSqsAsyncClient;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import software.amazon.awssdk.services.sqs.model.SendMessageBatchRequestEntry;

/**
 * This example shows the core framework being used to processing messages place onto the queue with a dynamic level of concurrency via the
 * {@link ConcurrentMessageBroker}. The rate of concurrency is randomly changed every 10 seconds to a new value between 0 and 10.
 *
 * <p>This example will also show how the performance of the message processing can be improved by prefetching messages via the
 * {@link PrefetchingMessageRetriever}.
 *
 * <p>While this is running you should see the messages being processed and the number of messages that are concurrently being processed. This will highlight
 * how the concurrency can change during the running of the application.
 */
@Slf4j
public class ConcurrentBrokerExample {

    private static final long CONCURRENCY_LEVEL_PERIOD_IN_MS = 5000L;

    private static final int CONCURRENCY_LEVEL_LIMIT = 10;

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public static void main(final String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Data
    @AllArgsConstructor
    private static class Request {

        private final String key;
    }

    @Slf4j
    @SuppressWarnings("WeakerAccess")
    public static class MessageConsumer {

        private static final AtomicInteger concurrentMessagesBeingProcessed = new AtomicInteger(0);

        private final Random processingTimeRandom = new Random();

        public void method(@Payload final Request request, @MessageId final String messageId) throws InterruptedException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
