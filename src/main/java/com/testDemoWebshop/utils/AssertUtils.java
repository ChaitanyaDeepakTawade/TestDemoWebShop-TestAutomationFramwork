package com.testDemoWebshop.utils;

import org.testng.Assert;

/**
 * Utility class for centralized test assertions.
 *
 * @author ChaitanyaTawade
 * @createdDate 22 Dec 2026
 */

public final class AssertUtils {

    private AssertUtils() {
        // Prevent object creation
    }

    // String / Object Equality
    public static void assertEquals(
            Object actual, Object expected, String message) {

        try {
            Assert.assertEquals(actual, expected, message);
            Log.info("PASS: " + message);

        } catch (AssertionError e) {
            Log.error("FAIL: " + message
                    + " | Expected: " + expected
                    + " | Actual: " + actual);
            throw e;
        }
    }

    // Decimal Equality (prices): allows a small difference between the values
    public static void assertEquals(
            double actual, double expected, double delta, String message) {

        try {
            Assert.assertEquals(actual, expected, delta, message);
            Log.info("PASS: " + message);

        } catch (AssertionError e) {
            Log.error("FAIL: " + message
                    + " | Expected: " + expected
                    + " | Actual: " + actual);
            throw e;
        }
    }

    // True Assertion
    public static void assertTrue(boolean condition, String message) {

        try {
            Assert.assertTrue(condition, message);
            Log.info("PASS: " + message);

        } catch (AssertionError e) {
            Log.error("FAIL: " + message);
            throw e;
        }
    }

    // False Assertion
    public static void assertFalse(boolean condition, String message) {

        try {
            Assert.assertFalse(condition, message);
            Log.info("PASS: " + message);

        } catch (AssertionError e) {
            Log.error("FAIL: " + message);
            throw e;
        }
    }

    // Null Assertion
    public static void assertNotNull(Object actual, String message) {

        try {
            Assert.assertNotNull(actual, message);
            Log.info("PASS: " + message);

        } catch (AssertionError e) {
            Log.error("FAIL: " + message);
            throw e;
        }
    }

    // Null Assertion
    public static void assertNull(Object actual, String message) {

        try {
            Assert.assertNull(actual, message);
            Log.info("PASS: " + message);

        } catch (AssertionError e) {
            Log.error("FAIL: " + message);
            throw e;
        }
    }
}

