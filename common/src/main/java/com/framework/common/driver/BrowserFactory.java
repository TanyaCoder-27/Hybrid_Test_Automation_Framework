package com.framework.common.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import com.framework.common.utils.ConfigReader;

/**
 * Factory class to create WebDriver instances for different browsers
 * Supports Chrome, Edge, and Firefox with enhanced configurations
 */
public class BrowserFactory {

    /**
     * Creates WebDriver instance based on browser type from configuration
     * @return WebDriver instance
     */
    public static WebDriver createDriver() {
        String browserType = ConfigReader.get("browser.type", "chrome").toLowerCase();
        
        switch (browserType) {
            case "chrome":
                return createChromeDriver();
            case "edge":
                return createEdgeDriver();
            case "firefox":
                return createFirefoxDriver();
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserType);
        }
    }

    /**
     * Creates Chrome WebDriver with enhanced options
     * @return ChromeDriver instance
     */
    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        
        // Basic options
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-geolocation");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        
        // Enhanced ad-blocking options
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-translate");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-features=TranslateUI,BlinkGenPropertyTrees");
        options.addArguments("--disable-ipc-flooding-protection");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-web-security");
        options.addArguments("--disable-component-extensions-with-background-pages");
        options.addArguments("--disable-default-apps");
        options.addArguments("--disable-background-networking");
        options.addArguments("--disable-client-side-phishing-detection");
        options.addArguments("--disable-component-update");
        
        // Experimental options
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        
        // Check if headless mode is enabled
        String headlessMode = ConfigReader.get("browser.headless", "false");
        if ("true".equalsIgnoreCase(headlessMode)) {
            options.addArguments("--headless");
        }

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }

    /**
     * Creates Edge WebDriver with enhanced options
     * @return EdgeDriver instance
     */
    private static WebDriver createEdgeDriver() {
        EdgeOptions options = new EdgeOptions();
        
        // Basic options
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-geolocation");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        
        // Enhanced options
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-translate");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-features=TranslateUI");
        options.addArguments("--disable-ipc-flooding-protection");
        options.addArguments("--disable-blink-features=AutomationControlled");
        
        // Experimental options
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        
        // Check if headless mode is enabled
        String headlessMode = ConfigReader.get("browser.headless", "false");
        if ("true".equalsIgnoreCase(headlessMode)) {
            options.addArguments("--headless");
        }

        WebDriver driver = new EdgeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }

    /**
     * Creates Firefox WebDriver with enhanced options
     * @return FirefoxDriver instance
     */
    private static WebDriver createFirefoxDriver() {
        FirefoxOptions options = new FirefoxOptions();
        
        // Basic options
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-geolocation");
        
        // Enhanced options
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-translate");
        
        // Check if headless mode is enabled
        String headlessMode = ConfigReader.get("browser.headless", "false");
        if ("true".equalsIgnoreCase(headlessMode)) {
            options.addArguments("--headless");
        }

        WebDriver driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        return driver;
    }
}
