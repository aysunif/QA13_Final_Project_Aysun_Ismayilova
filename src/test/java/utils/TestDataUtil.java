package utils;

import models.UserData;

public final class TestDataUtil {

    public static final String DEFAULT_CUSTOMER_EMAIL = "customer@practicesoftwaretesting.com";
    public static final String DEFAULT_CUSTOMER_PASSWORD = "welcome01";
    public static final String DEFAULT_CUSTOMER_NAME = "Jane Doe";

    private static final String NEW_USER_PASSWORD = "Str0ng!Pass2026";

    public static final String ADMIN_EMAIL = "admin@practicesoftwaretesting.com";
    public static final String ADMIN_PASSWORD = "welcome01";

    private TestDataUtil() {
    }

    public static String uniqueEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }

    public static UserData newUser() {
        return new UserData("Test", "Student", uniqueEmail(), NEW_USER_PASSWORD);
    }
}
