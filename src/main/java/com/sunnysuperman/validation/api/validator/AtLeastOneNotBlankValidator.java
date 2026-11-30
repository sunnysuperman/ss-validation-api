package com.sunnysuperman.validation.api.validator;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;

import com.sunnysuperman.validation.api.AtLeastOneNotBlank;

import jakarta.validation.ConstraintDeclarationException;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Evaluates named fields without depending on Spring.
 */
public final class AtLeastOneNotBlankValidator implements ConstraintValidator<AtLeastOneNotBlank, Object> {
    private String[] fields;

    @Override
    public void initialize(AtLeastOneNotBlank annotation) {
        fields = annotation.fields().clone();
        if (fields.length == 0) {
            throw new ConstraintDeclarationException("AtLeastOneNotBlank requires at least one field");
        }
        for (String field : fields) {
            if (field == null || field.isBlank()) {
                throw new ConstraintDeclarationException("AtLeastOneNotBlank field name must not be blank");
            }
        }
    }

    @Override
    @SuppressWarnings("java:S3011")
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        for (String name : fields) {
            Field field = findField(value.getClass(), name);
            if (field == null) {
                throw new ConstraintDeclarationException("Unknown AtLeastOneNotBlank field: " + name);
            }
            try {
                field.setAccessible(true);
                if (hasContent(field.get(value))) {
                    return true;
                }
            } catch (IllegalAccessException exception) {
                throw new ConstraintDeclarationException("Cannot read AtLeastOneNotBlank field: " + name, exception);
            }
        }
        return false;
    }

    private static Field findField(Class<?> type, String name) {
        for (Class<?> current = type; current != null && current != Object.class; current = current.getSuperclass()) {
            try {
                return current.getDeclaredField(name);
            } catch (NoSuchFieldException ignored) {
                // Continue through the class hierarchy.
            }
        }
        return null;
    }

    private static boolean hasContent(Object value) {
        if (value == null) {
            return false;
        }
        if (value instanceof CharSequence) {
            return !value.toString().isBlank();
        }
        if (value instanceof Collection<?>) {
            return !((Collection<?>) value).isEmpty();
        }
        if (value instanceof Map<?, ?>) {
            return !((Map<?, ?>) value).isEmpty();
        }
        if (value instanceof Optional<?>) {
            Optional<?> optional = (Optional<?>) value;
            return optional.isPresent() && hasContent(optional.get());
        }
        if (value.getClass().isArray()) {
            return Array.getLength(value) > 0;
        }
        return true;
    }
}
