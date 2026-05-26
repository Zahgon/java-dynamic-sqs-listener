package com.jashmore.sqs.annotations.core.fifo;

import com.jashmore.documentation.annotations.Nullable;
import com.jashmore.sqs.container.fifo.FifoMessageListenerContainerProperties;
import com.jashmore.sqs.placeholder.PlaceholderResolver;
import com.jashmore.sqs.util.string.StringUtils;
import java.time.Duration;
import java.util.function.Supplier;

/**
 * Parser that is used to transform a {@link FifoQueueListener} annotation to a {@link FifoMessageListenerContainerProperties}.
 */
public class FifoQueueListenerParser {

    private final PlaceholderResolver placeholderResolver;

    public FifoQueueListenerParser(final PlaceholderResolver placeholderResolver) {
        this.placeholderResolver = placeholderResolver;
    }

    public FifoMessageListenerContainerProperties parse(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the concurrency rate for the listener.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the concurrency supplier
     * @see FifoMessageListenerContainerProperties#concurrencyLevel() for more details
     */
    protected Supplier<Integer> concurrencySupplier(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the concurrency polling rate for the listener.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the concurrency supplier
     * @see FifoMessageListenerContainerProperties#concurrencyPollingRate() for more details
     */
    protected Supplier<Duration> concurrencyPollingRateSupplier(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the maximum number of messages that should be downloaded per message group at once.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the maximum messages in group supplier
     * @see FifoMessageListenerContainerProperties#maximumMessagesInMessageGroup() for more details
     */
    protected Supplier<Integer> maximumMessagesInGroupSupplier(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the maximum number of message groups that can be downloaded at once.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the maximum message groups supplier
     * @see FifoMessageListenerContainerProperties#maximumCachedMessageGroups() for more details
     */
    protected Supplier<Integer> maximumCachedMessageGroupsSupplier(final FifoQueueListener annotation) {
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
     * @see FifoMessageListenerContainerProperties#errorBackoffTime() for more details
     */
    protected Supplier<Duration> errorBackoffTimeSupplier(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns the duration that the message should be invisible from other consumers.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the message visibility timeout supplier
     * @see FifoMessageListenerContainerProperties#messageVisibilityTimeout() for more details
     */
    protected Supplier<Duration> messageVisibilityTimeoutSupplier(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns whether any extra messages downloaded should be processed before shutdown.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the process extra messages supplier
     * @see FifoMessageListenerContainerProperties#tryAndProcessAnyExtraRetrievedMessagesOnShutdown() for more details
     */
    protected Supplier<Boolean> tryAndProcessAnyExtraRetrievedMessagesOnShutdownSupplier(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the annotation to construct a supplier that returns whether currently processing messages should be interrupted on shutdown.
     *
     * <p>Can be overridden to provide custom logic.
     *
     * @param annotation the annotation to parse
     * @return the interrupt message processing on shutdown supplier
     * @see FifoMessageListenerContainerProperties#interruptThreadsProcessingMessagesOnShutdown() for more details
     */
    protected Supplier<Boolean> interruptThreadsProcessingMessagesOnShutdownSupplier(final FifoQueueListener annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
