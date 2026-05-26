package com.jashmore.sqs.annotations.decorator.visibilityextender;

import com.jashmore.documentation.annotations.VisibleForTesting;
import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.decorator.AutoVisibilityExtenderMessageProcessingDecorator;
import com.jashmore.sqs.decorator.AutoVisibilityExtenderMessageProcessingDecoratorProperties;
import com.jashmore.sqs.decorator.MessageProcessingDecoratorFactory;
import com.jashmore.sqs.decorator.MessageProcessingDecoratorFactoryException;
import com.jashmore.sqs.placeholder.PlaceholderResolver;
import com.jashmore.sqs.util.annotation.AnnotationUtils;
import com.jashmore.sqs.util.string.StringUtils;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * Factory used to wrap any message listeners with an {@link AutoVisibilityExtender @AutoVisibilityExtender} annotation with a
 * {@link AutoVisibilityExtenderMessageProcessingDecorator}.
 */
public class AutoVisibilityExtenderMessageProcessingDecoratorFactory implements MessageProcessingDecoratorFactory<AutoVisibilityExtenderMessageProcessingDecorator> {

    private final PlaceholderResolver placeholderResolver;

    public AutoVisibilityExtenderMessageProcessingDecoratorFactory(final PlaceholderResolver placeholderResolver) {
        this.placeholderResolver = placeholderResolver;
    }

    @Override
    public Optional<AutoVisibilityExtenderMessageProcessingDecorator> buildDecorator(final SqsAsyncClient sqsAsyncClient, final QueueProperties queueProperties, final String identifier, final Object bean, final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    AutoVisibilityExtenderMessageProcessingDecoratorProperties buildConfigurationProperties(final AutoVisibilityExtender annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Duration getMessageVisibilityTimeout(final AutoVisibilityExtender annotation) {
        return getDurationFromSeconds("visibilityTimeoutInSeconds", annotation::visibilityTimeoutInSecondsString, annotation::visibilityTimeoutInSeconds);
    }

    private Duration getMaximumDuration(final AutoVisibilityExtender annotation) {
        return getDurationFromSeconds("maximumDurationInSeconds", annotation::maximumDurationInSecondsString, annotation::maximumDurationInSeconds);
    }

    private Duration getBufferDuration(final AutoVisibilityExtender annotation) {
        return getDurationFromSeconds("bufferTimeInSeconds", annotation::bufferTimeInSecondsString, annotation::bufferTimeInSeconds);
    }

    private Duration getDurationFromSeconds(final String propertyName, final Supplier<String> stringProperty, final Supplier<Integer> integerSupplier) {
        final String stringPropertyValue = stringProperty.get();
        if (StringUtils.hasText(stringPropertyValue)) {
            return Duration.ofSeconds(Integer.parseInt(placeholderResolver.resolvePlaceholders(stringPropertyValue)));
        }
        final Integer integerValue = integerSupplier.get();
        if (integerValue == null || integerValue <= 0) {
            throw new IllegalArgumentException(propertyName + " should be set/positive");
        }
        return Duration.ofSeconds(integerValue);
    }
}
