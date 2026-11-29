package utilities;

import org.junit.jupiter.api.Assertions;

/**
 * Shared assertion helpers for step definitions.
 * Assertions belong to the test layer, not to page objects.
 */
public final class AssertionUtils {

    private AssertionUtils() {
        // Utility class: no instances
    }

    public static void assertContains(String expected, String actual) {
        Assertions.assertTrue(actual != null && actual.contains(expected),
                "Expected text to contain: '" + expected + "' but was: '" + actual + "'");
    }
}
