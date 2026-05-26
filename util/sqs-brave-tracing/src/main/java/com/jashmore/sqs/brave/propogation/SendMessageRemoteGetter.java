package com.jashmore.sqs.brave.propogation;

import static brave.Span.Kind.PRODUCER;
import brave.Span;
import brave.Tracing;
import brave.propagation.Propagation;
import brave.propagation.TraceContext;
import java.util.Map;
import java.util.Optional;
import software.amazon.awssdk.services.sqs.model.MessageAttributeValue;

/**
 * Used to consume the tracing information from the message attributes of the SQS message.
 *
 * @see SendMessageRemoteSetter for placing this information into the message attributes
 */
public class SendMessageRemoteGetter implements Propagation.RemoteGetter<Map<String, MessageAttributeValue>> {

    @Override
    public Span.Kind spanKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String get(final Map<String, MessageAttributeValue> request, final String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper static function to create an extractor for this {@link Propagation.RemoteGetter}.
     *
     * @param tracing trace instrumentation utilities
     * @return the extractor
     */
    public static TraceContext.Extractor<Map<String, MessageAttributeValue>> create(final Tracing tracing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
