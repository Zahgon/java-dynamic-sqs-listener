package com.jashmore.sqs.micronaut.container;

import com.jashmore.sqs.container.MessageListenerContainer;
import jakarta.inject.Singleton;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.extern.slf4j.Slf4j;

@Singleton
@Slf4j
public class MicronautMessageListenerContainerRegistry {

    private final ConcurrentMap<String, MessageListenerContainer> messageListenerContainers = new ConcurrentHashMap<>();

    synchronized void put(MessageListenerContainer container) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<String, MessageListenerContainer> getContainerMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
