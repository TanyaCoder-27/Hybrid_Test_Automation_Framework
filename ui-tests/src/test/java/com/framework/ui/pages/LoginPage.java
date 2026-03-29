package com.framework.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.framework.common.driver.DriverManager;

public class LoginPage extends BasePage {
	//constructor
	public LoginPage(WebDriver driver) {
		super(driver);
	}
    //WebDriver driver = DriverManager.getDriver();

    By loginLink = By.xpath("//a[contains(text(),'Signup / Login')]");
    By emailField = By.name("email");
    By passwordField = By.name("password");
    By loginButton = By.xpath("//button[contains(text(),'Login')]");              
    By loggedInUser = By.xpath("//a[contains(text(),'Logged in as')]");
    By loginfailedMessage = By.xpath("//p[contains(text(),'incorrect')]");
    //By errorMessage = By.xpath("//*[contains(text(),'incorrect') or contains(text(),'Incorrect')]");
    By errorMessage = By.xpath("//p[@style='color: red;']");
   //
    public void clickLogin() {
        driver.findElement(loginLink).click();
    }
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    /*
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
	*/
    public void clickLoginButton() {
    	driver.findElement(loginButton).click();
    
    }
    public void openWebsite() {
        driver.get("https://automationexercise.com");
    }

    public boolean isLoginSuccessful() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//a[contains(text(),'Logged in as')]")
        )).isDisplayed();
    }
    
    public boolean isErrorMessageDisplayed() {
    	//based on loginfailedMessage
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 	    return wait.until(ExpectedConditions.visibilityOfElementLocated(loginfailedMessage)).isDisplayed();
  
    }
   
    
    /*
    public boolean isErrorMessageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//p[@style='color: red;']")
                )
            );

            System.out.println("Error message found: " + error.getText());

            return error.isDisplayed();

        } catch (Exception e) {
            System.out.println("Error not found!");
            return false;
        }
    }
     */
}