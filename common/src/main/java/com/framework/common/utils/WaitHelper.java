package com.framework.common.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitHelper {

    private static final int DEFAULT_TIMEOUT = 10;
    private static final int POLLING_INTERVAL = 500;

    public static void waitForElementToBeVisible(WebDriver driver, By locator) {
        waitForElementToBeVisible(driver, locator, DEFAULT_TIMEOUT);
    }

    public static void waitForElementToBeVisible(WebDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void waitForElementToBeClickable(WebDriver driver, By locator) {
        waitForElementToBeClickable(driver, locator, DEFAULT_TIMEOUT);
    }

    public static void waitForElementToBeClickable(WebDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForElementToDisappear(WebDriver driver, By locator) {
        waitForElementToDisappear(driver, locator, DEFAULT_TIMEOUT);
    }

    public static void waitForElementToDisappear(WebDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementWithFluentWait(WebDriver driver, By locator) {
        return waitForElementWithFluentWait(driver, locator, DEFAULT_TIMEOUT);
    }

    public static WebElement waitForElementWithFluentWait(WebDriver driver, By locator, int timeoutInSeconds) {
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                .pollingEvery(Duration.ofMillis(POLLING_INTERVAL))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(driver1 -> driver1.findElement(locator));
    }

    public static void waitForPageToLoad(WebDriver driver) {
        waitForPageToLoad(driver, DEFAULT_TIMEOUT);
    }

    public static void waitForPageToLoad(WebDriver driver, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(webDriver -> 
            "complete".equals(((JavascriptExecutor) webDriver).executeScript("return document.readyState"))
        );
    }

    public static void waitForTitleContains(WebDriver driver, String title) {
        waitForTitleContains(driver, title, DEFAULT_TIMEOUT);
    }

    public static void waitForTitleContains(WebDriver driver, String title, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.titleContains(title));
    }

    public static boolean isElementVisible(WebDriver driver, By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isElementPresent(WebDriver driver, By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void waitForTextToBePresent(WebDriver driver, By locator, String text) {
        waitForTextToBePresent(driver, locator, text, DEFAULT_TIMEOUT);
    }

    public static void waitForTextToBePresent(WebDriver driver, By locator, String text, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }
}
