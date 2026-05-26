package com.jashmore.sqs.brave;

import static java.util.stream.Collectors.toMap;
import brave.Span;
import brave.Tracing;
import brave.propagation.TraceContext;
import com.jashmore.sqs.brave.propogation.SendMessageRemoteSetter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import software.amazon.awssdk.core.SdkRequest;
import software.amazon.awssdk.core.interceptor.Context;
import software.amazon.awssdk.core.interceptor.ExecutionAttribute;
import software.amazon.awssdk.core.interceptor.ExecutionAttributes;
import software.amazon.awssdk.core.interceptor.ExecutionInterceptor;
import software.amazon.awssdk.http.SdkHttpResponse;
import software.amazon.awssdk.services.sqs.model.BatchResultErrorEntry;
import software.amazon.awssdk.services.sqs.model.MessageAttributeValue;
import software.amazon.awssdk.services.sqs.model.SendMessageBatchRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageBatchRequestEntry;
import software.amazon.awssdk.services.sqs.model.SendMessageBatchResponse;
import software.amazon.awssdk.services.sqs.model.SendMessageBatchResultEntry;

/**
 * {@link ExecutionInterceptor} that is used to create spans for the {@link SendMessageBatchRequest}
 * and each individual message in the request.
 *
 * <p>Information about each message's span is included in the message attributes of the message
 * for consumers to continue the trace.
 */
public class SendMessageBatchTracingExecutionInterceptor implements ExecutionInterceptor {

    static final ExecutionAttribute<Map<String, Span>> MESSAGE_SPANS_EXECUTION_ATTRIBUTE = new ExecutionAttribute<>("message-spans");

    private final Tracing tracing;

    private final SpanDecorator spanDecorator;

    private final TraceContext.Injector<Map<String, MessageAttributeValue>> messageAttributeInjector;

    public SendMessageBatchTracingExecutionInterceptor(final Tracing tracing) {
        this(tracing, SpanDecorator.DEFAULT);
    }

    public SendMessageBatchTracingExecutionInterceptor(final Tracing tracing, final SpanDecorator spanDecorator) {
        this(tracing, spanDecorator, SendMessageRemoteSetter.create(tracing));
    }

    public SendMessageBatchTracingExecutionInterceptor(final Tracing tracing, final SpanDecorator spanDecorator, final TraceContext.Injector<Map<String, MessageAttributeValue>> injector) {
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

    private Span startSpanForMessage(final SendMessageBatchRequest request, final SendMessageBatchRequestEntry requestEntry) {
        final Span messageSpan = tracing.tracer().nextSpan();
        if (!messageSpan.isNoop()) {
            spanDecorator.decorateMessageSpan(request, requestEntry, messageSpan);
        }
        messageSpan.start();
        return messageSpan;
    }

    private SendMessageBatchRequestEntry injectSpanInformationIntoMessage(final SendMessageBatchRequestEntry entry, final Span span) {
        final Map<String, MessageAttributeValue> currentMessageAttributes = new HashMap<>(entry.messageAttributes());
        messageAttributeInjector.inject(span.context(), currentMessageAttributes);
        return entry.toBuilder().messageAttributes(currentMessageAttributes).build();
    }

    /**
     * Decorator that can be used to override the default span configurations, otherwise the {@link
     * SpanDecorator#DEFAULT} can be used.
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
         * @param entry   the entry for the message being handled
         * @param span    the span corresponding to this message
         */
        default void decorateMessageSpan(final SendMessageBatchRequest request, final SendMessageBatchRequestEntry entry, final Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Decorator called for each message when the entire HTTP request to SQS fails.
         *
         * @param request      the request that was sent to SQS
         * @param httpResponse the http response that indicates the failure
         * @param span         the span to apply decorations to
         */
        default void decorateRequestFailedMessageSpan(final SendMessageBatchRequest request, final SdkHttpResponse httpResponse, final Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Decorator called for each message that was successfully published to SQS.
         *
         * @param response     the response for the request
         * @param httpResponse the underlying http response
         * @param entry        the message entry that was a success
         * @param span         the span corresponding to this message
         */
        default void decorateMessageSuccessfulSpan(final SendMessageBatchResponse response, final SdkHttpResponse httpResponse, final SendMessageBatchResultEntry entry, final Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Decorator called for each message that failed to be published to SQS.
         *
         * <p>Note that this is only called if the underlying HTTP was a success but individual
         * messages failed to be processed.
         *
         * @param response     the response for the request
         * @param httpResponse the underlying http response
         * @param entry        the message entry that was a failure
         * @param span         the span corresponding to this message
         */
        default void decorateMessageFailureSpan(final SendMessageBatchResponse response, final SdkHttpResponse httpResponse, final BatchResultErrorEntry entry, final Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
