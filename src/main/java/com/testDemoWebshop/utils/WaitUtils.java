package com.testDemoWebshop.utils;

import java.util.function.Predicate;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.options.WaitUntilState;

import com.testDemoWebshop.config.ConfigReader;
import com.testDemoWebshop.exceptions.ElementActionException;

/**
 * All waits of the framework. No fixed sleeps: every wait ends as soon as the page is ready.
 * Times come from config.properties: explicitWait (elements) and pageLoadTimeout (pages).
 *
 * waitFor...  the test cannot continue without it, so a timeout throws an exception
 * is...       waits too, but returns false on timeout, so it can be used in assertions
 *
 * @author ChaitanyaTawade
 * @createdDate 31 Dec 2026
 */
public final class WaitUtils {

    private static final Logger log = LogManager.getLogger(WaitUtils.class);

    private WaitUtils() {
    }

    // ==================================================
    // ELEMENT WAITS
    // ==================================================

    public static void waitForVisible(Locator locator) {
        waitForState(locator, WaitForSelectorState.VISIBLE);
    }

    public static void waitForHidden(Locator locator) {
        waitForState(locator, WaitForSelectorState.HIDDEN);
    }

    public static void waitForAttached(Locator locator) {
        waitForState(locator, WaitForSelectorState.ATTACHED);
    }

    public static boolean isVisible(Locator locator) {
        return reachesState(locator, WaitForSelectorState.VISIBLE);
    }

    public static boolean isHidden(Locator locator) {
        return reachesState(locator, WaitForSelectorState.HIDDEN);
    }

    /** True as soon as one of the two elements is visible. */
    public static boolean isAnyVisible(Locator first, Locator second) {
        return isVisible(anyVisible(first, second));
    }

    /** Locator for whichever of the two elements is visible. */
    public static Locator anyVisible(Locator first, Locator second) {
        return first.or(second)
                .filter(new Locator.FilterOptions().setVisible(true))
                .first();
    }

    // ==================================================
    // PAGE WAITS
    // ==================================================

    /** Waits for the URL and for the new page to be readable. */
    public static void waitForUrl(Page page, Predicate<String> condition, String expected) {
        try {
            page.waitForURL(condition, new Page.WaitForURLOptions()
                    .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                    .setTimeout(pageLoadTimeout()));
        } catch (TimeoutError e) {
            throw new ElementActionException("Page did not open. Expected URL: " + expected
                    + " | Current URL: " + page.url(), e);
        }
    }

    public static void waitForUrlContains(Page page, String text) {
        waitForUrl(page, url -> url.contains(text), "contains '" + text + "'");
    }

    public static boolean isUrlContaining(Page page, String text) {
        try {
            waitForUrlContains(page, text);
            return true;
        } catch (ElementActionException e) {
            log.warn(e.getMessage());
            return false;
        }
    }

    // ==================================================
    // TIMES FROM CONFIG (in milliseconds)
    // ==================================================

    public static double explicitWait() {
        return ConfigReader.getInt("explicitWait") * 1000.0;
    }

    public static double pageLoadTimeout() {
        return ConfigReader.getInt("pageLoadTimeout") * 1000.0;
    }

    private static void waitForState(Locator locator, WaitForSelectorState state) {
        try {
            locator.waitFor(new Locator.WaitForOptions()
                    .setState(state)
                    .setTimeout(explicitWait()));
        } catch (TimeoutError e) {
            throw new ElementActionException("Element was not " + state.name().toLowerCase()
                    + " within " + ConfigReader.getInt("explicitWait") + " seconds: " + locator, e);
        }
    }

    // Only a timeout means "no". Any other error, such as a closed browser, is still thrown.
    private static boolean reachesState(Locator locator, WaitForSelectorState state) {
        try {
            waitForState(locator, state);
            return true;
        } catch (ElementActionException e) {
            log.warn(e.getMessage());
            return false;
        }
    }
}
