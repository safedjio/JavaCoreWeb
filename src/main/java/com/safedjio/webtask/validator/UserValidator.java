package com.safedjio.webtask.validator;

public final class UserValidator {
    private static final String EMAIL_REGEX    = "^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$";
    private static final String USERNAME_REGEX = "^[\\w\\u0400-\\u04FF_\\-]{3,50}$";
    private UserValidator() {}

    public static boolean isValidUsername(String u) {
        return u != null && u.length() >= 3 && u.length() <= 50 && u.matches(USERNAME_REGEX);
    }

    public static boolean isValidPassword(String p) {
        return p != null && p.length() >= 6 && p.length() <= 50;
    }

    public static boolean isValidEmail(String e) {
        return e != null && e.matches(EMAIL_REGEX);
    }
}
