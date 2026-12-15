
package com.testDemoWebshop.base;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.testDemoWebshop.config.ConfigReader;
import com.testDemoWebshop.driver.DriverFactory;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.reports.ReportManager;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;

/**
 * Centralized browser setup and teardown.
 *
 * @author ChaitanyaTawade
 * @createdDate 07 Dec 2026
 */

public class BaseTest {

    protected Page page;
    protected PageManager pages;
    protected BrowserContext context;

    private static final Logger log =
            LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {

        log.info("========== Test Execution Started ==========");

        try {

            // Initialize Browser
            String browser = ConfigReader.getProperty("browser");
            String headLessMode = ConfigReader.getProperty("headless");

            DriverManager.setBrowser(
                    DriverFactory.createDriver(browser, headLessMode)
            );

            // Create BrowserContext
            context = DriverManager.getBrowser().newContext(
                    new Browser.NewContextOptions()
                            .setViewportSize(null)
            );

            DriverManager.setBrowserContext(context);

            // Start Playwright Tracing
            context.tracing().start(
                    new Tracing.StartOptions()
                            .setScreenshots(true)
                            .setSnapshots(true)
                            .setSources(true)
            );

            // Create Page
            page = context.newPage();
            DriverManager.setPage(page);

            // Navigate to Application
            page.navigate(ConfigReader.getProperty("url"));

            // Initialize Page Manager
            pages = new PageManager(page);

            log.info("Browser initialized successfully: {}", browser);

        } catch (Exception e) {

            log.error("Failed to initialize browser", e);

            DriverFactory.quitDriver();

            throw e;
        }
    }

    @AfterMethod
    public void tearDown(ITestResult result) throws Exception {

        log.info("Closing browser");

        String testName = result.getMethod().getMethodName();

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
        );

        try {

            if (context != null) {

                // Create Trace Folder
                Path traceFolder = Paths.get(
                        ReportManager.getExecutionFolder(),
                        "Traces"
                );

                Files.createDirectories(traceFolder);

                // Generate Unique Trace File
                Path tracePath = traceFolder.resolve(
                        testName + "_" + timestamp + "_trace.zip"
                );

                // Stop Tracing and Save ZIP
                context.tracing().stop(
                        new Tracing.StopOptions()
                                .setPath(tracePath)
                );

                log.info("Playwright trace saved: {}", tracePath);
            }

        } catch (Exception e) {

            log.error("Error while saving Playwright trace", e);

            throw e;

        } finally {

            // Always Close Browser
            try {
                DriverFactory.quitDriver();
            } finally {

                page = null;
                pages = null;
                context = null;

                log.info("========== Test Execution Completed ==========");
            }
        }
    }
}
