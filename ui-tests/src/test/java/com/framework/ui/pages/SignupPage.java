package com.framework.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.framework.common.driver.DriverManager;

public class SignupPage extends BasePage {

    //constructor
		public SignupPage(WebDriver driver) {
		super(driver);
	}

    By signupLoginLink = By.xpath("//a[contains(text(),'Signup / Login')]");
    By nameField = By.name("name");
    By emailField = By.xpath("//input[@data-qa='signup-email']");
    By signupButton = By.xpath("//button[@data-qa='signup-button']");
    By password = By.id("password");
    By firstName = By.id("first_name");
    By lastName = By.id("last_name");
    By address = By.id("address1");
    By state = By.id("state");
    By city = By.id("city");
    By zipcode = By.id("zipcode");
    By mobile = By.id("mobile_number");
    By createAccountBtn = By.xpath("//button[@data-qa='create-account']");
    By accountCreatedMsg = By.xpath("//b[text()='Account Created!']");
    By mrRadio = By.id("id_gender1");
    By mrsRadio = By.id("id_gender2");

    public void openSignupPage() {
        driver.get("https://automationexercise.com");
        driver.findElement(signupLoginLink).click();
    }

    public void enterNameAndEmail(String name, String email) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(signupButton).click();
    }
    
    public void fillRegistrationForm(String pass) {
    	driver.findElement(mrRadio).click(); // Select Mr. by default
        driver.findElement(password).sendKeys(pass);
        driver.findElement(firstName).sendKeys("Test");
        driver.findElement(lastName).sendKeys("User");
        driver.findElement(address).sendKeys("Hyderabad");
        driver.findElement(state).sendKeys("Telangana");
        driver.findElement(city).sendKeys("Hyderabad");
        driver.findElement(zipcode).sendKeys("500001");
        driver.findElement(mobile).sendKeys("9876543210");
        driver.findElement(createAccountBtn).click();
    }
    
    
    
    
    public boolean isAccountCreated() {
        try {
            return driver.findElement(accountCreatedMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}