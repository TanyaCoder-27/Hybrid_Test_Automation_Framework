package com.framework.ui.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.framework.common.driver.DriverManager;
import com.framework.common.utils.ScreenshotUtil;

public class Hooks {

    @Before
    public void setup() {
        DriverManager.getDriver();
        //maximize window and set implicit wait
        DriverManager.getDriver().manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            // Capture screenshot on test failure
            String screenshotPath = ScreenshotUtil.captureScreenshotOnFailure(
                DriverManager.getDriver(), 
                scenario.getName(), 
                new Throwable("Scenario failed: " + scenario.getName())
            );
            
            // Attach screenshot to Cucumber report if needed
            if (screenshotPath != null) {
                System.out.println("Screenshot captured for failed scenario: " + scenario.getName());
            }
        }
        
        DriverManager.quitDriver();
    }
}