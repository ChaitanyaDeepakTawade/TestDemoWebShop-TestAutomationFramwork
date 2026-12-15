package com.testDemoWebshop.reports;

/**
 * Integrated Extent Spark Report for execution results
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    // Thread-local test instance for parallel execution
    private static final ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    // Initialize Extent Report
    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(ReportManager.getReportPath());

            spark.config().setDocumentTitle("Automation Report");
            spark.config().setReportName("Automation Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Framework", "Selenium Automation");
            extent.setSystemInfo("Language", "Java");
            extent.setSystemInfo("Test Runner", "TestNG");
        }

        return extent;
    }

    // Create current test
    public static void setTest(ExtentTest test) {
        extentTest.set(test);
    }

    // Get current test
    public static ExtentTest getTest() {
        return extentTest.get();
    }

    // Remove current test
    public static void unload() {
        extentTest.remove();
    }

    // Flush report - writes the final report to disk.
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
