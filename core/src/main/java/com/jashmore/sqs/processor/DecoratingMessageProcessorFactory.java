package com.jashmore.sqs.processor;

import com.jashmore.sqs.QueueProperties;
import com.jashmore.sqs.decorator.MessageProcessingDecorator;
import com.jashmore.sqs.decorator.MessageProcessingDecoratorFactory;
import com.jashmore.sqs.util.collections.CollectionUtils;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * Factory used to wrap the provided {@link MessageProcessor} with a {@link DecoratingMessageProcessor} if there are
 * {@link MessageProcessingDecorator}s that should be applied.
 *
 * <p>These decorators may be global that should be applied to message listeners or {@link MessageProcessingDecorator} that should only be applied to a
 * specific message listener via a {@link MessageProcessingDecoratorFactory}.
 */
public class DecoratingMessageProcessorFactory {

    private final List<MessageProcessingDecorator> globalDecorators;

    private final List<MessageProcessingDecoratorFactory<? extends MessageProcessingDecorator>> decoratorFactories;

    public DecoratingMessageProcessorFactory(final List<MessageProcessingDecorator> globalDecorators, final List<MessageProcessingDecoratorFactory<? extends MessageProcessingDecorator>> decoratorFactories) {
        this.globalDecorators = globalDecorators;
        this.decoratorFactories = decoratorFactories;
    }

    public MessageProcessor decorateMessageProcessor(final SqsAsyncClient sqsAsyncClient, final String identifier, final QueueProperties queueProperties, final Object bean, final Method method, final MessageProcessor delegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
