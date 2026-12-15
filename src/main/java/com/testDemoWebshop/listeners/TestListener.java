package com.testDemoWebshop.listeners;

/**
 * Managed test pass, fail, skip and screenshot attachment .extent reporting ,log4j ,test failure screen shot logic.
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import com.testDemoWebshop.reports.ExtentManager;
import com.testDemoWebshop.reports.ReportManager;
import com.testDemoWebshop.utils.Log;
import com.testDemoWebshop.utils.ScreenshotUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.apache.logging.log4j.core.config.Configurator;
import org.testng.IExecutionListener;
import org.testng.ITestContext;

public class TestListener implements ITestListener,IExecutionListener  {

    private static ExtentReports extent;

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
    	
        extent = ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {

        // Initialize execution folder before Log4j2 is used
        ExtentTest test = ExtentManager.getInstance()
                .createTest(result.getMethod().getMethodName());

        ExtentManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        try {
            ExtentTest extentTest = test.get();

            if (extentTest != null) {
                extentTest.pass("Test Passed");
            }

        } finally {
            test.remove();
        }
     // Test Completed
        ExtentManager.unload();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        try {
            ExtentTest extentTest = test.get();

            if (extentTest == null) {
                extentTest = extent.createTest(
                        result.getMethod().getMethodName()
                );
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
                    result.getMethod().getMethodName()
            );

            // Attach screenshot
            if (screenshotPath != null) {

                try {
                	 Log.error(
                            "Screenshot captured at failure",
                            MediaEntityBuilder
                                    .createScreenCaptureFromPath(screenshotPath)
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
            test.remove();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        try {
            ExtentTest extentTest = test.get();

            if (extentTest == null) {
                extentTest = extent.createTest(
                        result.getMethod().getMethodName()
                );
            }

            Throwable error = result.getThrowable();

            if (error != null) {
                extentTest.skip(error);
            } else {
                extentTest.skip("Test Skipped");
            }

        } finally {
            test.remove();
        }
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
