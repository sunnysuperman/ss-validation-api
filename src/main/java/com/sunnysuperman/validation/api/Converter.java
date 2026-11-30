package com.sunnysuperman.validation.api;

import java.lang.annotation.Annotation;

/** Implementations are shared between requests and must be thread-safe. */
public interface Converter<A extends Annotation, T> {
    Class<A> annotationType();

    Class<T> valueType();

    T convert(T value, A conversionAnnotation);
}
