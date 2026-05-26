package com.jashmore.sqs.argument.messageid;

import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.argument.ArgumentResolutionException;
import com.jashmore.sqs.argument.ArgumentResolver;
import com.jashmore.sqs.argument.MethodParameter;
import com.jashmore.sqs.util.annotation.AnnotationUtils;
import software.amazon.awssdk.services.sqs.model.Message;

/**
 * Argument resolver for parameters annotated with the {@link MessageId} annotation.
 */
public class MessageIdArgumentResolver implements ArgumentResolver<String> {

    @Override
    public boolean canResolveParameter(final MethodParameter methodParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String resolveArgumentForParameter(final QueueProperties queueProperties, final MethodParameter methodParameter, final Message message) throws ArgumentResolutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
