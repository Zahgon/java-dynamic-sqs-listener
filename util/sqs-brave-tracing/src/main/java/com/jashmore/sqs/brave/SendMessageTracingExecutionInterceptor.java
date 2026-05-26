package com.jashmore.sqs.brave;

import brave.Span;
import brave.Tracing;
import brave.propagation.TraceContext;
import com.jashmore.sqs.brave.propogation.SendMessageRemoteSetter;
import java.util.HashMap;
import java.util.Map;
import software.amazon.awssdk.core.SdkRequest;
import software.amazon.awssdk.core.interceptor.Context;
import software.amazon.awssdk.core.interceptor.ExecutionAttribute;
import software.amazon.awssdk.core.interceptor.ExecutionAttributes;
import software.amazon.awssdk.core.interceptor.ExecutionInterceptor;
import software.amazon.awssdk.http.SdkHttpResponse;
import software.amazon.awssdk.services.sqs.model.MessageAttributeValue;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageResponse;

/**
 * {@link ExecutionInterceptor} that will add tracing information to the message attributes of a SQS
 * message placed onto the queue.
 *
 * <p>This will allow the trace to be continued by all consuming services.
 */
public class SendMessageTracingExecutionInterceptor implements ExecutionInterceptor {

    static final ExecutionAttribute<Span> SPAN_EXECUTION_ATTRIBUTE = new ExecutionAttribute<>("span");

    private final Tracing tracing;

    private final TraceContext.Injector<Map<String, MessageAttributeValue>> messageAttributeInjector;

    private final SpanDecorator spanDecorator;

    public SendMessageTracingExecutionInterceptor(final Tracing tracing) {
        this(tracing, SpanDecorator.DEFAULT);
    }

    public SendMessageTracingExecutionInterceptor(final Tracing tracing, final SpanDecorator spanDecorator) {
        this(tracing, spanDecorator, SendMessageRemoteSetter.create(tracing));
    }

    public SendMessageTracingExecutionInterceptor(final Tracing tracing, final SpanDecorator spanDecorator, final TraceContext.Injector<Map<String, MessageAttributeValue>> injector) {
        this.tracing = tracing;
        this.spanDecorator = spanDecorator;
        this.messageAttributeInjector = injector;
    }

    @Override
    public void beforeExecution(final Context.BeforeExecution context, final ExecutionAttributes executionAttributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SdkRequest modifyRequest(final Context.ModifyRequest context, final ExecutionAttributes executionAttributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterExecution(final Context.AfterExecution context, final ExecutionAttributes executionAttributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decorator that can be used to override the default span configurations, otherwise the {@link
     * SendMessageTracingExecutionInterceptor.SpanDecorator#DEFAULT} can be used.
     *
     * <p>This would be helpful if you want to send extra information or remove some of the tags
     * being sent as they are not relevant for your use case.
     */
    @SuppressWarnings("unused")
    public interface SpanDecorator {

        SpanDecorator DEFAULT = new SpanDecorator() {
        };

        /**
         * Decorate the message span before the message is sent to SQS.
         *
         * @param request the original request
         * @param span    the span corresponding to this message
         */
        default void decorateMessageSpan(final SendMessageRequest request, final Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Decorate the message span when the message was successfully published to SQS.
         *
         * @param request         the request published to SQS
         * @param response        the response received
         * @param sdkHttpResponse the underlying HTTP response
         * @param span            the span for this message to decorate
         */
        default void decorateMessageSpanOnSuccess(final SendMessageRequest request, final SendMessageResponse response, final SdkHttpResponse sdkHttpResponse, final Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Decorate the message span when the message failed to be published to SQS.
         *
         * @param request         the request published to SQS
         * @param response        the response received
         * @param sdkHttpResponse the underlying HTTP response
         * @param span            the span for this message to decorate
         */
        default void decorateMessageSpanOnFailure(final SendMessageRequest request, final SendMessageResponse response, final SdkHttpResponse sdkHttpResponse, final Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
