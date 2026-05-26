package com.jashmore.sqs.client;

import com.jashmore.sqs.placeholder.PlaceholderResolver;
import java.util.concurrent.ExecutionException;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * Default implementation that allows placeholders to be included in the string that will be replaced before
 * calling out to the SQS server to get the Queue URL.
 */
public class DefaultPlaceholderQueueResolver implements QueueResolver {

    private final PlaceholderResolver placeholderResolver;

    public DefaultPlaceholderQueueResolver(final PlaceholderResolver placeholderResolver) {
        this.placeholderResolver = placeholderResolver;
    }

    @Override
    public String resolveQueueUrl(final SqsAsyncClient sqsAsyncClient, final String queueNameOrUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
