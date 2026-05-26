package com.jashmore.sqs.annotations.core.prefetch;

import com.jashmore.documentation.annotations.Nullable;
import com.jashmore.documentation.annotations.Positive;
import com.jashmore.documentation.annotations.PositiveOrZero;
import com.jashmore.sqs.container.prefetching.PrefetchingMessageListenerContainerProperties;
import com.jashmore.sqs.placeholder.PlaceholderResolver;
import com.jashmore.sqs.util.string.StringUtils;
import java.time.Duration;
import java.util.function.Supplier;

/**
 * Parser that is used to transform a {@link PrefetchingQueueListener} annotation to a {@link PrefetchingMessageListenerContainerProperties}.
 */
public class PrefetchingQueueListenerParser {

    private final PlaceholderResolver placeholderResolver;

    public PrefetchingQueueListenerParser(final PlaceholderResolver placeholderResolver) {
        this.placeholderResolver = placeholderResolver;
    }

    public PrefetchingMessageListenerContainerProperties parse(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the concurrency rate for the listener.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the concurrency supplier
     * @see PrefetchingMessageListenerContainerProperties#concurrencyLevel() for more details
     */
    protected Supplier<Integer> concurrencySupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the concurrency polling rate for the listener.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the concurrency supplier
     * @see PrefetchingMessageListenerContainerProperties#concurrencyPollingRate() for more details
     */
    protected Supplier<Duration> concurrencyPollingRateSupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the minimum desired messages to be prefetched.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the message visibility timeout supplier
     * @see PrefetchingMessageListenerContainerProperties#desiredMinPrefetchedMessages() for more details
     */
    protected Supplier<Integer> desiredMinPrefetchedMessagesSupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the maximum number of messages that can be prefetched.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the max prefetched messages supplier
     * @see PrefetchingMessageListenerContainerProperties#maxPrefetchedMessages() for more details
     */
    protected Supplier<Integer> maxPrefetchedMessagesSupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the duration the container should back off if there was an error handling messages within
     * the framework.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the backoff time supplier
     * @see PrefetchingMessageListenerContainerProperties#errorBackoffTime() for more details
     */
    protected Supplier<Duration> errorBackoffTimeSupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the duration that the message should be invisible from other consumers.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the message visibility timeout supplier
     * @see PrefetchingMessageListenerContainerProperties#messageVisibilityTimeout() for more details
     */
    protected Supplier<Duration> messageVisibilityTimeoutSupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns whether any extra messages downloaded should be processed before shutdown.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the process extra messages supplier
     * @see PrefetchingMessageListenerContainerProperties#processAnyExtraRetrievedMessagesOnShutdown() () for more details
     */
    protected Supplier<Boolean> tryAndProcessAnyExtraRetrievedMessagesOnShutdownSupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns whether currently processing messages should be interrupted on shutdown.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the interrupt message processing on shutdown supplier
     * @see PrefetchingMessageListenerContainerProperties#interruptThreadsProcessingMessagesOnShutdown() for more details
     */
    protected Supplier<Boolean> interruptThreadsProcessingMessagesOnShutdownSupplier(final PrefetchingQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
