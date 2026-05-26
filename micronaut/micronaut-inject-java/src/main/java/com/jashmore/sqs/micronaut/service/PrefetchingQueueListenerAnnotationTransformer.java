package com.jashmore.sqs.micronaut.service;

import io.micronaut.context.annotation.Executable;
import io.micronaut.core.annotation.AnnotationValue;
import io.micronaut.core.annotation.NonNull;
import io.micronaut.inject.annotation.NamedAnnotationTransformer;
import io.micronaut.inject.visitor.VisitorContext;
import java.lang.annotation.Annotation;
import java.util.List;

public class PrefetchingQueueListenerAnnotationTransformer implements NamedAnnotationTransformer {

    @Override
    @NonNull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<AnnotationValue<?>> transform(AnnotationValue<Annotation> annotation, VisitorContext visitorContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
