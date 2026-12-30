package com.testDemoWebshop.listeners;

/**
 * Managed test pass, fail, skip and screenshot attachment .extent reporting ,log4j ,test failure screen shot logic.
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import com.testDemoWebshop.config.ConfigReader;
import com.testDemoWebshop.reports.ExtentManager;
import com.testDemoWebshop.reports.ReportManager;
import com.testDemoWebshop.utils.Log;
import com.testDemoWebshop.utils.ScreenshotUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import java.nio.file.Paths;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.apache.logging.log4j.core.config.Configurator;
import org.testng.IExecutionListener;
import org.testng.ITestContext;

public class TestListener implements ITestListener,IExecutionListener  {

    private static ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
    	
        extent = ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {

        // Initialize execution folder before Log4j2 is used
        ExtentTest test = createReportTest(result);

        ExtentManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        try {
            ExtentTest extentTest = ExtentManager.getTest();

            if (extentTest != null) {
                extentTest.pass("Test Passed");
            }

        } finally {
            // Test Completed
            ExtentManager.unload();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        try {
            ExtentTest extentTest = ExtentManager.getTest();

            if (extentTest == null) {
                extentTest = createReportTest(result);
                ExtentManager.setTest(extentTest);
            }

            Throwable error = result.getThrowable();

            if (error != null) {
            	Log.error(error);
                Log.info("Failure Reason: " + error.getMessage());
            } else {
            	Log.error("Test failed without exception details");
            }

            // Capture screenshot
            String screenshotPath = ScreenshotUtils.captureScreenshot(
                    result.getMethod().getMethodName() + "_" + getBrowserName(result)
            );

            // Attach screenshot
            if (screenshotPath != null) {

                try {
                	 // Path relative to the report, so the image also opens in Jenkins or on another computer
                	 String reportImagePath = "screenshots/" + Paths.get(screenshotPath).getFileName();

                	 Log.error(
                            "Screenshot captured at failure",
                            MediaEntityBuilder
                                    .createScreenCaptureFromPath(reportImagePath)
                                    .build()
                    );

                } catch (Exception e) {
         
                    Log.warn("Screenshot attachment failed: " + e.getMessage());
                }
            }

        }catch (Exception e) {

            Log.error("Error while processing test failure: "
                    + e.getMessage());

        } finally {
            ExtentManager.unload();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        try {
            ExtentTest extentTest = ExtentManager.getTest();

            if (extentTest == null) {
                extentTest = createReportTest(result);
                ExtentManager.setTest(extentTest);
            }

            Throwable error = result.getThrowable();

            if (error != null) {
                extentTest.skip(error);
            } else {
                extentTest.skip("Test Skipped");
            }

        } finally {
            ExtentManager.unload();
        }
    }

    // Report entry shows the browser, for example "verifySortBy [edge]".
    // The category lets you filter the report by browser.
    private ExtentTest createReportTest(ITestResult result) {

        String browser = getBrowserName(result);

        return ExtentManager.getInstance()
                .createTest(result.getMethod().getMethodName() + " [" + browser + "]")
                .assignCategory(browser);
    }

    // Same rule as BaseTest: testng.xml first, then config.properties
    private String getBrowserName(ITestResult result) {

        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");

        return browser == null || browser.isBlank()
                ? ConfigReader.getProperty("browser") : browser;
    }

    @Override
    public void onFinish(ITestContext context) {

        if (extent != null) {
            extent.flush();
            ExtentManager.flushReport();
        }
    }

    @Override
    public void onExecutionStart() {
    	// Step 1: Create execution folder and set system property
        String folder = ReportManager.getExecutionFolder();

        // Step 2: Reload Log4j2 configuration using the new property
        Configurator.reconfigure();

    }
}
