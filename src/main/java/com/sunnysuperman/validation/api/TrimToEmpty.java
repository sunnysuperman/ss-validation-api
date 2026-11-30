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
 * Trims strings and converts null or blank values to empty strings on the
 * annotated value or current object.
 */
@Documented
@Inherited
@Target({ FIELD, METHOD, PARAMETER, TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Conversion
public @interface TrimToEmpty {
    String message() default "";
}
