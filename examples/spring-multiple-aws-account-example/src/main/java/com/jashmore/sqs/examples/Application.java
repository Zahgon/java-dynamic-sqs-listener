package com.jashmore.sqs.examples;

import com.jashmore.sqs.client.DefaultSqsAsyncClientProvider;
import com.jashmore.sqs.client.SqsAsyncClientProvider;
import com.jashmore.sqs.elasticmq.ElasticMqSqsAsyncClient;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

@SpringBootApplication
@EnableScheduling
@Slf4j
public class Application {

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates the {@link SqsAsyncClientProvider} that will allow multiple AWS Account SQS queues to be queried.
     *
     * @return the provider to use
     * @throws InterruptedException if it was interrupted while building the clients
     */
    @Bean
    public SqsAsyncClientProvider sqsAsyncClientProvider() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
