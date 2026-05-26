package com.jashmore.sqs.examples;

import com.jashmore.sqs.annotations.core.basic.QueueListener;
import com.jashmore.sqs.annotations.core.prefetch.PrefetchingQueueListener;
import com.jashmore.sqs.spring.config.QueueListenerConfiguration;
import com.jashmore.sqs.util.LocalSqsAsyncClientImpl;
import com.jashmore.sqs.util.SqsQueuesConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.pekko.http.scaladsl.Http;
import org.elasticmq.rest.sqs.SQSRestServer;
import org.elasticmq.rest.sqs.SQSRestServerBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * This example creates two queues using a local in-memory ElasticMQ server which are listened again by the {@link MessageListeners} class. Two examples
 * of setting up message listeners are provided:
 * <ul>
 *     <li>{@link MessageListeners#batching(String)} uses a {@link QueueListener @QueueListener} to listen to messages concurrently and retrieving
 *     messages in batches</li>
 *     <li>{@link MessageListeners#prefetching(String)} uses a {@link PrefetchingQueueListener @PrefetchingQueueListener} to listen to messages concurrently
 *     and retrieving messages by prefetching them before they are needed</li>
 * </ul>
 */
@SpringBootApplication
@EnableScheduling
@Slf4j
public class Application {

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Connects to an internal ElasticMQ SQS Server, this will replace the {@link SqsAsyncClient} provided by
     * {@link QueueListenerConfiguration#sqsAsyncClient()}.
     *
     * @return client used for communicating a local in-memory SQS
     */
    @Bean
    public SqsAsyncClient sqsAsyncClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
