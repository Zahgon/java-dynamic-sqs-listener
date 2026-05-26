package com.jashmore.sqs.argument.attribute;

import static java.time.ZoneOffset.UTC;
import static software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName.APPROXIMATE_FIRST_RECEIVE_TIMESTAMP;
import static software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName.SENT_TIMESTAMP;
import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.argument.ArgumentResolutionException;
import com.jashmore.sqs.argument.ArgumentResolver;
import com.jashmore.sqs.argument.MethodParameter;
import com.jashmore.sqs.util.annotation.AnnotationUtils;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.Optional;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName;

public class MessageSystemAttributeArgumentResolver implements ArgumentResolver<Object> {

    @Override
    public boolean canResolveParameter(final MethodParameter methodParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object resolveArgumentForParameter(final QueueProperties queueProperties, final MethodParameter methodParameter, final Message message) throws ArgumentResolutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object handleTimeStampAttributes(final Class<?> parameterType, final MessageSystemAttributeName messageSystemAttributeName, final String attributeValue) {
        if (parameterType == Instant.class) {
            return Instant.ofEpochMilli(Long.parseLong(attributeValue));
        }
        if (parameterType == OffsetDateTime.class) {
            return OffsetDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(attributeValue)), UTC);
        }
        throw new ArgumentResolutionException("Unsupported parameter type " + parameterType.getName() + " for system attribute " + messageSystemAttributeName.toString());
    }
}
