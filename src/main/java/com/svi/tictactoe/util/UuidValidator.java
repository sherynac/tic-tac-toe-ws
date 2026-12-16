package com.svi.tictactoe.util;

import javax.ws.rs.BadRequestException;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Validates UUID values before they are used as file names.
 */
public final class UuidValidator {

    public static final String UUID_PATTERN =
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";

    private static final Pattern PATTERN = Pattern.compile(UUID_PATTERN);

    private UuidValidator() {
    }

    public static boolean isValid(String value) {
        if (value == null || !PATTERN.matcher(value).matches()) {
            return false;
        }
        try {
            UUID.fromString(value);
            return true;
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }

    public static void requireValid(String value, String fieldName) {
        if (!isValid(value)) {
            throw new BadRequestException(fieldName + " must be a valid UUID.");
        }
    }
}
