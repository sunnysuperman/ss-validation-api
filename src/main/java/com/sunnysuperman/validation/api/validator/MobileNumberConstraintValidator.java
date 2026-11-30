package com.sunnysuperman.validation.api.validator;

import java.util.regex.Pattern;

import com.sunnysuperman.validation.api.MobileNumber;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Checks the accepted country-code and phone-number syntax without changing the
 * value.
 */
public final class MobileNumberConstraintValidator implements ConstraintValidator<MobileNumber, CharSequence> {
    private static final Pattern CHINA_NUMBER = Pattern.compile("1[3-9]\\d{9}");
    private static final String CHINA_NUMBER_PREFIX = "86";

    private boolean allowEmpty;

    @Override
    public void initialize(MobileNumber constraintAnnotation) {
        allowEmpty = constraintAnnotation.allowEmpty();
    }

    @Override
    public boolean isValid(CharSequence value, ConstraintValidatorContext context) {
        if (value == null || value.length() == 0) {
            return allowEmpty;
        }
        String text = value.toString();
        if (text.length() > 15) {
            return false;
        }
        int separator = text.indexOf('-');
        String countryCode = separator <= 0 ? CHINA_NUMBER_PREFIX : text.substring(0, separator);
        String number = separator <= 0 ? text : text.substring(separator + 1);
        if (!digits(countryCode) || !digits(number)) {
            return false;
        }
        return !CHINA_NUMBER_PREFIX.equals(countryCode) || CHINA_NUMBER.matcher(number).matches();
    }

    private static boolean digits(String value) {
        if (value.isEmpty()) {
            return false;
        }
        for (int index = 0; index < value.length(); index++) {
            char digit = value.charAt(index);
            if (digit < '0' || digit > '9') {
                return false;
            }
        }
        return true;
    }
}
