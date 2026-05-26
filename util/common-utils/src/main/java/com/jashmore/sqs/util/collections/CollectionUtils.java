package com.jashmore.sqs.util.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import lombok.experimental.UtilityClass;

/**
 * Collection helper functions that can be used instead of having a Guava dependency.
 */
@UtilityClass
public class CollectionUtils {

    public <T> List<T> immutableListOf(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> immutableListOf(T one, T two) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> immutableListOf(T one, T two, T three) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> immutableListOf(T one, T two, T three, T four) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> immutableListOf(T one, T two, T three, T four, T five) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> immutableListFrom(Collection<T> one, Collection<T> two) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, S> Map<T, S> immutableMapOf(T keyOne, S valueOne, T keyTwo, S valueTwo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper collector that will convert a {@link java.util.stream.Stream} containing {@link Map.Entry}s to a {@link Map} from the entry key to value.
     *
     * @param <K> the type of the key for the map
     * @param <V> the type of the value for the map
     * @return a collector for collecting the stream
     */
    public <K, V> Collector<Map.Entry<K, V>, ?, Map<K, V>> pairsToMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
