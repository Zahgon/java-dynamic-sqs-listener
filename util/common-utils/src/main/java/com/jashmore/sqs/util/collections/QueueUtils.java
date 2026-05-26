package com.jashmore.sqs.util.collections;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import java.time.Duration;
import java.util.Collection;
import java.util.concurrent.BlockingQueue;
import lombok.experimental.UtilityClass;

@UtilityClass
public class QueueUtils {

    /**
     * Try to obtain the desired number of elements from the {@link BlockingQueue} over the given period of time.
     *
     * <p>If there was not that many elements obtained in the given time period, return as many as currently available.
     *
     * @param queue             the queue to drain from
     * @param drainToCollection the collection to drain the elements into
     * @param desiredElements   the number of elements to try and obtain
     * @param durationToWait    the amount of time that an be used to drain
     * @param <T>               the type of the queue elements
     * @throws InterruptedException if the the thread was interrupted while waiting for elements
     */
    public <T> void drain(final BlockingQueue<T> queue, final Collection<T> drainToCollection, final int desiredElements, final Duration durationToWait) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
