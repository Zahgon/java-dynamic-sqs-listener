package com.jashmore.sqs.argument.visibility;

import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.processor.argument.VisibilityExtender;
import java.util.concurrent.Future;
import lombok.AllArgsConstructor;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.ChangeMessageVisibilityRequest;
import software.amazon.awssdk.services.sqs.model.Message;

/**
 * Default implementation of the {@link VisibilityExtender} that increases the visibility of the message by sending a change message visibility request.
 *
 * @see SqsAsyncClient#changeMessageVisibility(ChangeMessageVisibilityRequest)
 */
@AllArgsConstructor
public class DefaultVisibilityExtender implements VisibilityExtender {

    private final SqsAsyncClient sqsAsyncClient;

    private final QueueProperties queueProperties;

    private final Message message;

    @Override
    public Future<?> extend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<?> extend(final int visibilityExtensionInSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
