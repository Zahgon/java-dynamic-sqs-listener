package com.jashmore.examples.spring.aws;

import com.jashmore.sqs.annotations.core.basic.QueueListener;
import com.jashmore.sqs.argument.payload.Payload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class Application {

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Process the message.
     *
     * @param payload the payload of the message
     */
    @QueueListener("${sqs.queues.queueUrl}")
    public void messageListener(@Payload final String payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
