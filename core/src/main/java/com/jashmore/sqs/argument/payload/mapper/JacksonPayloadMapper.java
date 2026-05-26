package com.jashmore.sqs.argument.payload.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import lombok.AllArgsConstructor;
import software.amazon.awssdk.services.sqs.model.Message;

/**
 * Cast the message body to a Java Bean using a Jackson {@link ObjectMapper}.
 */
@AllArgsConstructor
public class JacksonPayloadMapper implements PayloadMapper {

    private final ObjectMapper objectMapper;

    @Override
    public Object map(Message message, Class<?> clazz) throws PayloadMappingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
