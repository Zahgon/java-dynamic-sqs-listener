package com.jashmore.sqs.retriever.prefetch;

import com.jashmore.documentation.annotations.Min;
import com.jashmore.documentation.annotations.Nullable;
import com.jashmore.documentation.annotations.Positive;
import com.jashmore.documentation.annotations.PositiveOrZero;
import java.time.Duration;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.NonNull;
import lombok.ToString;

@Builder(toBuilder = true)
@ToString
@EqualsAndHashCode
public class StaticPrefetchingMessageRetrieverProperties implements PrefetchingMessageRetrieverProperties {

    @NonNull
    private final Integer desiredMinPrefetchedMessages;

    @NonNull
    private final Integer maxPrefetchedMessages;

    private final Duration messageVisibilityTimeout;

    private final Duration errorBackoffTime;

    @Override
    @Positive
    public int getDesiredMinPrefetchedMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Min(1)
    public int getMaxPrefetchedMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    @Positive
    public Duration getMessageVisibilityTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    @PositiveOrZero
    public Duration getErrorBackoffTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
