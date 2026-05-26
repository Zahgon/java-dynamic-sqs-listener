package com.jashmore.sqs.placeholder;

import com.jashmore.documentation.annotations.Nonnull;
import java.util.HashMap;
import java.util.Map;

/**
 * Simple implementation of a {@link PlaceholderResolver} that just does a simple string
 * replace from a static map of values. This is mostly only useful for testing.
 */
public class StaticPlaceholderResolver implements PlaceholderResolver {

    private final Map<String, String> placeholderMap;

    public StaticPlaceholderResolver() {
        this.placeholderMap = new HashMap<>();
    }

    public StaticPlaceholderResolver withMapping(final String from, final String to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String resolvePlaceholders(@Nonnull final String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
