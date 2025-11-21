package saucedemo.utils;


import org.testng.asserts.SoftAssert;

public class Verify {
    private static final ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);

    public static void verifyTrue(boolean condition, String message) {
        softAssert.get().assertTrue(condition, message);
    }

    public static void verifyEquals(Object actual, Object expected, String message) {
        softAssert.get().assertEquals(actual, expected, message);
    }

    public static void assertAll() {
        try {
            softAssert.get().assertAll();
        } finally {
            softAssert.remove();
        }
    }
}

