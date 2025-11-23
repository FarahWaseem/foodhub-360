package com.foodhub.customer.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

/**
 * Custom phone number validator
 * Supports various phone number formats
 */
public class PhoneValidator implements ConstraintValidator<ValidPhone, String> {
    
    // Supports formats like: +1234567890, 123-456-7890, (123) 456-7890, 1234567890
    private static final String PHONE_PATTERN = 
        "^(\\+?[1-9]\\d{1,14}|[0-9\\-\\s\\(\\)]{10,})$";
    
    private static final Pattern pattern = Pattern.compile(PHONE_PATTERN);

    @Override
    public void initialize(ValidPhone constraintAnnotation) {
    }

    @Override
    public boolean isValid(String phone, ConstraintValidatorContext context) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        // Remove common formatting characters for validation
        String cleaned = phone.replaceAll("[\\s\\-\\(\\)]", "");
        return pattern.matcher(cleaned).matches() && cleaned.length() >= 10;
    }
}

