package util;


import exception.ValidateException;

import java.util.UUID;
import java.util.regex.Pattern;

public final class Validator {
    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Zа-яА-Я ]{2,50}$");

    public static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new ValidateException("Name should not be empty.");
        }
        if (!NAME_PATTERN.matcher(name).matches()) {
            throw new ValidateException("Name can be in Russian or English without numbers.");
        }
    }

    public static UUID validateUuid(String uuid) {
        if (uuid == null || uuid.isBlank()) {
            throw new ValidateException("UUID should not be empty.");
        }
        try {
            return UUID.fromString(uuid);
        } catch (IllegalArgumentException e) {
            throw new ValidateException("Invalid UUID format.");
        }
    }

    public static Integer validatePage(String pageStr) {
        try {
            Integer page = Integer.parseInt(pageStr);
            if (page < 1) {
                throw new ValidateException("Page starts with 1.");
            }
            return page;
        } catch (NumberFormatException e) {
            throw new ValidateException("Invalid page format.");
        }
    }


}
