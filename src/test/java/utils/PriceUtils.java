package utils;

import java.math.BigDecimal;

public final class PriceUtils {

    private PriceUtils() {
    }

    public static BigDecimal parse(String text) {
        String cleaned = text.replaceAll("[^0-9.]", "");
        return new BigDecimal(cleaned);
    }
}
