package com.sunnysuperman.validation.api;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.sunnysuperman.validation.api.validator.AtLeastOneNotBlankValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/**
 * Requires at least one named field to contain a non-blank value.
 */
@Documented
@Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(AtLeastOneNotBlank.List.class)
@Constraint(validatedBy = AtLeastOneNotBlankValidator.class)
public @interface AtLeastOneNotBlank {
    String message() default "至少填写一个字段";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    String[] fields();

    @Documented
    @Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @interface List {
        AtLeastOneNotBlank[] value();
    }
}
