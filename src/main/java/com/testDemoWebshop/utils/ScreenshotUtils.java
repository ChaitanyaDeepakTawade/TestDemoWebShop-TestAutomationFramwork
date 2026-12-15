
package com.testDemoWebshop.utils;

/**
 * Captures screenshots for failed test cases.
 *
 * @author ChaitanyaTawade
 * @createdDate 07 Dec 2026
 */

import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.reports.ReportManager;

import com.microsoft.playwright.Page;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.Paths;

public class ScreenshotUtils {

    public static String captureScreenshot(String testName) {

        Page page = DriverManager.getPage();

        if (page == null) {
            return null;
        }

        try {

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String safeTestName = testName.replaceAll(
                    "[^a-zA-Z0-9_-]", "_");

            File screenshotFolder =
                    new File(ReportManager.getScreenshotFolder());

            if (!screenshotFolder.exists()) {
                screenshotFolder.mkdirs();
            }

            File destination = new File(
                    screenshotFolder,
                    safeTestName + "_" + timestamp + ".png"
            );

            page.screenshot(
                    new Page.ScreenshotOptions()
                            .setPath(Paths.get(destination.getAbsolutePath()))
                            .setFullPage(true)
            );

            return destination.getAbsolutePath();

        } catch (RuntimeException e) {

            System.err.println(
                    "Screenshot capture failed: " + e.getMessage());

            return null;
        }
    }
}
