package com.safedjio.webtask.validator;
import java.math.BigDecimal;

public final class ItemValidator {
    private ItemValidator() {}
    public static boolean isValid(String title, String author, BigDecimal price, int quantity) {
        return title != null && !title.isBlank() && title.length() <= 200
            && author != null && !author.isBlank() && author.length() <= 100
            && price != null && price.compareTo(BigDecimal.ZERO) > 0
            && quantity >= 0;
    }
}
