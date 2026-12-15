package com.testDemoWebshop.reports;

/**
 * Reporting folder managment 
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportManager {

    private static final String EXECUTION_FOLDER;
    

    static {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
        );

        EXECUTION_FOLDER = "reports/Execution_" + timestamp;

        new File(EXECUTION_FOLDER + "/screenshots").mkdirs();
        System.setProperty("execution.log.dir", EXECUTION_FOLDER);
     
    }

    public static String getExecutionFolder() {
        return EXECUTION_FOLDER;
    }

    public static String getReportPath() {
        return EXECUTION_FOLDER + "/ExtentReport.html";
    }

    public static String getScreenshotFolder() {
        return EXECUTION_FOLDER + "/screenshots";
    }
}
