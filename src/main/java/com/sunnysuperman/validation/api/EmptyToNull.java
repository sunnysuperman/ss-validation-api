package com.sunnysuperman.validation.api;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE;

import java.lang.annotation.Documented;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Converts empty strings to null without trimming. On an object or type,
 * applies only to its own and inherited String properties. Nested objects and
 * container elements are not traversed.
 */
@Documented
@Inherited
@Target({ FIELD, METHOD, PARAMETER, TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Conversion
public @interface EmptyToNull {
    String message() default "";
}
