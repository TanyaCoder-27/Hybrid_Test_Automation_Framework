package com.framework.common.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            // Create screenshots directory if it doesn't exist
            String screenshotDir = "screenshots";
            File directory = new File(screenshotDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Generate timestamp for unique filename
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String timestamp = dateFormat.format(new Date());
            
            // Create filename with test name and timestamp
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = screenshotDir + File.separator + fileName;

            // Take screenshot
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshot, new File(filePath));

            System.out.println("Screenshot captured: " + filePath);
            return filePath;

        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Error while taking screenshot: " + e.getMessage());
            return null;
        }
    }

    public static String captureScreenshotOnFailure(WebDriver driver, String testName, Throwable throwable) {
        try {
            String screenshotPath = captureScreenshot(driver, testName + "_FAILED");
            
            // Log the error details
            System.err.println("Test Failed: " + testName);
            System.err.println("Error: " + throwable.getMessage());
            System.err.println("Screenshot saved at: " + screenshotPath);
            
            return screenshotPath;
            
        } catch (Exception e) {
            System.err.println("Failed to capture failure screenshot: " + e.getMessage());
            return null;
        }
    }
}
