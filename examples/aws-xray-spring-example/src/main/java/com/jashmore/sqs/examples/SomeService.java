package com.jashmore.sqs.examples;

import com.amazonaws.xray.AWSXRay;
import com.amazonaws.xray.entities.Subsegment;
import java.util.Random;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SomeService {

    private static final Random RANDOM = new Random();

    public void someMethod() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
