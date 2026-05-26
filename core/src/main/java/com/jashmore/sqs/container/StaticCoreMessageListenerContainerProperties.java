package com.jashmore.sqs.container;

import com.jashmore.documentation.annotations.Nullable;
import com.jashmore.documentation.annotations.PositiveOrZero;
import java.time.Duration;
import lombok.Builder;
import lombok.Value;

@Value
@Builder(toBuilder = true)
public class StaticCoreMessageListenerContainerProperties implements CoreMessageListenerContainerProperties {

    Boolean shouldProcessAnyExtraRetrievedMessagesOnShutdown;

    Boolean shouldInterruptThreadsProcessingMessagesOnShutdown;

    Duration messageProcessingShutdownTimeout;

    Duration messageRetrieverShutdownTimeout;

    Duration messageResolverShutdownTimeout;

    Duration messageBrokerShutdownTimeout;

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
    public Duration getMessageProcessingShutdownTimeout() {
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
    public Duration getMessageResolverShutdownTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
