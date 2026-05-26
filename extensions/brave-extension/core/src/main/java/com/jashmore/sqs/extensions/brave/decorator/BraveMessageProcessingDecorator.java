package com.jashmore.sqs.extensions.brave.decorator;

import brave.Span;
import brave.Tracer;
import brave.Tracing;
import brave.propagation.TraceContext;
import brave.propagation.TraceContextOrSamplingFlags;
import com.jashmore.documentation.annotations.Nullable;
import com.jashmore.sqs.brave.propogation.SendMessageRemoteGetter;
import com.jashmore.sqs.decorator.MessageProcessingContext;
import com.jashmore.sqs.decorator.MessageProcessingDecorator;
import java.util.Map;
import java.util.function.BiFunction;
import lombok.Builder;
import lombok.Value;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.MessageAttributeValue;

/**
 * Message processing decorator that is used to add Brave tracing to the message processing thread.
 *
 * <p>If the SQS message contains Brave attributes they will be extracted and the trace will be continued from
 * here, otherwise a new trace will be started.
 */
public class BraveMessageProcessingDecorator implements MessageProcessingDecorator {

    private static final BiFunction<MessageProcessingContext, Message, String> DEFAULT_SPAN_NAME_CREATOR = (details, message) -> "sqs-listener-" + details.getListenerIdentifier();

    private final Tracer tracer;

    private final TraceContext.Extractor<Map<String, MessageAttributeValue>> traceExtractor;

    private final BiFunction<MessageProcessingContext, Message, String> spanNameCreator;

    public BraveMessageProcessingDecorator(final Tracing tracing) {
        this(tracing, Options.builder().build());
    }

    public BraveMessageProcessingDecorator(final Tracing tracing, final Options options) {
        this.tracer = tracing.tracer();
        this.traceExtractor = options.getTraceExtractor() != null ? options.getTraceExtractor() : SendMessageRemoteGetter.create(tracing);
        this.spanNameCreator = options.getSpanNameCreator() != null ? options.getSpanNameCreator() : DEFAULT_SPAN_NAME_CREATOR;
    }

    @Override
    public void onPreMessageProcessing(MessageProcessingContext context, Message message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMessageProcessingFailure(MessageProcessingContext context, Message message, Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMessageProcessingSuccess(MessageProcessingContext context, Message message, @Nullable Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMessageProcessingThreadComplete(MessageProcessingContext context, Message message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value
    @Builder
    public static class Options {

        /**
         * The extractor that will be used to obtain the trace information out of the message.
         *
         * @see SendMessageRemoteGetter#create(Tracing) for the default value
         */
        TraceContext.Extractor<Map<String, MessageAttributeValue>> traceExtractor;

        /**
         * Function that can be used to provide the name of the span, otherwise a default will be used.
         *
         * @see BraveMessageProcessingDecorator#DEFAULT_SPAN_NAME_CREATOR for the default value
         */
        BiFunction<MessageProcessingContext, Message, String> spanNameCreator;
    }
}
