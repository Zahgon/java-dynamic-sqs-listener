package com.jashmore.sqs.examples.schemaregistry;

import com.jashmore.sqs.registry.AvroSchemaRegistrySqsAsyncClient;
import java.net.URI;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.schema.registry.avro.AvroMessageConverterProperties;
import org.springframework.cloud.schema.registry.avro.AvroSchemaServiceManager;
import org.springframework.cloud.schema.registry.client.EnableSchemaRegistryClient;
import org.springframework.cloud.schema.registry.client.SchemaRegistryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;
import org.springframework.scheduling.annotation.EnableScheduling;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

@SpringBootApplication
@EnableScheduling
@EnableSchemaRegistryClient
@SuppressWarnings("checkstyle:javadocmethod")
public class ProducerTwoApplication {

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    public SqsAsyncClient sqsAsyncClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    public AvroSchemaRegistrySqsAsyncClient avroSchemaRegistrySqsAsyncClient(final SqsAsyncClient delegate, final SchemaRegistryClient schemaRegistryClient, final AvroSchemaServiceManager avroSchemaServiceManager, final AvroMessageConverterProperties avroMessageConverterProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
