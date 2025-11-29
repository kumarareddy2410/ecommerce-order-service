package io.ordermanagement.common.utils;

import io.ordermanagement.common.exceptions.BusinessException;

public final class ValidationUtils {
    
    private ValidationUtils() {}
    
    public static void validatePositiveNumber(Number value, String fieldName) {
        if (value == null || value.doubleValue() <= 0) {
            throw new BusinessException(fieldName + " must be positive");
        }
    }
    
    public static void validateNotNull(Object value, String fieldName) {
        if (value == null) {
            throw new BusinessException(fieldName + " cannot be null");
        }
    }
    
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new BusinessException(fieldName + " cannot be empty");
        }
    }
}