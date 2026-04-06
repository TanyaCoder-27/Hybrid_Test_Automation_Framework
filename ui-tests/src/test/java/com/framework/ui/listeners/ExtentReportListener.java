package com.framework.ui.listeners;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.framework.common.driver.DriverManager;
import com.framework.common.utils.ScreenshotUtil;

/**
 * ExtentReports listener for generating detailed HTML reports
 * Provides comprehensive test execution reporting with screenshots
 */
public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        // Initialize ExtentReports
        String reportPath = System.getProperty("user.dir") + "/target/extent-reports/";
        new File(reportPath).mkdirs();
        
        String fileName = "ExtentReport_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".html";
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath + fileName);
        
        // Configure report
        sparkReporter.config().setDocumentTitle("Hybrid Framework - UI Test Report");
        sparkReporter.config().setReportName("UI Automation Test Results");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setEncoding("UTF-8");
        
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        
        // Add system information
        extent.setSystemInfo("Framework", "Hybrid Automation Framework");
        extent.setSystemInfo("Browser", System.getProperty("browser.type", "chrome"));
        extent.setSystemInfo("Environment", System.getProperty("environment", "test"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("User", System.getProperty("user.name"));
        extent.setSystemInfo("Test Started", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
    }

    @Override
    public void onTestStart(ITestResult result) {
        // Create test node
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
        
        // Add test description
        String testDescription = result.getMethod().getDescription();
        
        if (testDescription != null && !testDescription.isEmpty()) {
            extentTest.info("<b>Test Description:</b> " + testDescription);
        }
        
        extentTest.info("<b>Test Class:</b> " + result.getTestClass().getName());
        extentTest.info("<b>Priority:</b> " + result.getMethod().getPriority());
        extentTest.info("<b>Groups:</b> " + String.join(", ", result.getMethod().getGroups()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest extentTest = test.get();
        extentTest.pass("<b>Test PASSED</b>");
        
        // Add execution time
        long duration = result.getEndMillis() - result.getStartMillis();
        extentTest.info("<b>Execution Time:</b> " + duration + " ms");
        
        // Add success details
        extentTest.info("<b>Test completed successfully</b>");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest extentTest = test.get();
        extentTest.fail("<b>Test FAILED</b>");
        
        // Add error details
        if (result.getThrowable() != null) {
            extentTest.fail("<b>Failure Reason:</b> " + result.getThrowable().getMessage());
            extentTest.fail(result.getThrowable());
        }
        
        // Add screenshot if available
        try {
            String screenshotPath = ScreenshotUtil.captureScreenshot(DriverManager.getDriver(), result.getMethod().getMethodName());
            if (screenshotPath != null) {
                extentTest.fail("<b>Screenshot:</b>", 
                    com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            }
        } catch (Exception e) {
            extentTest.info("<b>Screenshot capture failed:</b> " + e.getMessage());
        }
        
        // Add execution time
        long duration = result.getEndMillis() - result.getStartMillis();
        extentTest.info("<b>Execution Time:</b> " + duration + " ms");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest extentTest = test.get();
        extentTest.skip("<b>Test SKIPPED</b>");
        
        // Add skip reason
        if (result.getThrowable() != null) {
            extentTest.skip("<b>Skip Reason:</b> " + result.getThrowable().getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        // Generate summary
        ExtentTest summary = extent.createTest("Test Execution Summary");
        
        int totalTests = context.getAllTestMethods().length;
        int passedTests = context.getPassedTests().size();
        int failedTests = context.getFailedTests().size();
        int skippedTests = context.getSkippedTests().size();
        
        summary.info("<b>Total Tests:</b> " + totalTests);
        summary.info("<b>Passed:</b> " + passedTests);
        summary.info("<b>Failed:</b> " + failedTests);
        summary.info("<b>Skipped:</b> " + skippedTests);
        
        double passPercentage = (double) passedTests / totalTests * 100;
        summary.info("<b>Pass Percentage:</b> " + String.format("%.2f%%", passPercentage));
        
        // Calculate execution time
        long totalTime = context.getEndDate().getTime() - context.getStartDate().getTime();
        summary.info("<b>Total Execution Time:</b> " + (totalTime / 1000) + " seconds");
        
        // Flush report
        extent.flush();
        
        // Clear thread local
        test.remove();
    }
}
