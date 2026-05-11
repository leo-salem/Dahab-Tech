package com.saloom.task.util;

import com.saloom.task.exception.AppException;

public class Validator {

    public static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new AppException(400, fieldName + " is required");
        }
    }

    public static void requireLength(String value, String fieldName, int min, int max) {
        requireNonBlank(value, fieldName);
        int len = value.trim().length();
        if (len < min || len > max) {
            throw new AppException(400, fieldName + " must be between " + min + " and " + max + " characters");
        }
    }

    public static void requireUsername(String value) {
        requireLength(value, "username", 3, 50);
        if (!value.matches("[A-Za-z0-9_]+")) {
            throw new AppException(400, "username may contain letters, digits and underscores only");
        }
    }

    public static void requirePassword(String value) {
        requireLength(value, "password", 4, 100);
    }

    public static float requirePositiveFloat(String value, String fieldName) {
        requireNonBlank(value, fieldName);
        try {
            float f = Float.parseFloat(value.trim());
            if (f <= 0) {
                throw new AppException(400, fieldName + " must be greater than zero");
            }
            return f;
        } catch (NumberFormatException e) {
            throw new AppException(400, fieldName + " must be a number");
        }
    }

    public static int requirePositiveInt(String value, String fieldName) {
        requireNonBlank(value, fieldName);
        try {
            int i = Integer.parseInt(value.trim());
            if (i <= 0) {
                throw new AppException(400, fieldName + " must be greater than zero");
            }
            return i;
        } catch (NumberFormatException e) {
            throw new AppException(400, fieldName + " must be a number");
        }
    }
}
