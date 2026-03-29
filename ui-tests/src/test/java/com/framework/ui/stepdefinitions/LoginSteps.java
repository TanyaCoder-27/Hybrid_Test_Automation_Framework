package com.framework.ui.stepdefinitions;

import org.testng.Assert;

import com.framework.common.driver.DriverManager;
import com.framework.common.utils.ExcelUtils;
import com.framework.ui.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    LoginPage loginPage = new LoginPage(DriverManager.getDriver());

    @Given("user is on login page")
    public void user_is_on_login_page() {
        loginPage.openWebsite();
        loginPage.clickLogin();
    }


    @When("user enters valid email and password")
    public void user_enters_credentials() {
    	String path = "src/test/resources/testdata/loginData.xlsx";

        String email = ExcelUtils.getCellData(path, "Sheet1", 1, 0);
        String password = ExcelUtils.getCellData(path, "Sheet1", 1, 1);

        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        
        loginPage.clickLoginButton();
    }
    
    @When("user enters invalid email and password")
    public void user_enters_invalid_credentials() {

        String path = "src/test/resources/testdata/loginData.xlsx";

        String email = ExcelUtils.getCellData(path, "Sheet1", 2, 0);
        String password = ExcelUtils.getCellData(path, "Sheet1", 2, 1);

        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }

    @Then("user should login successfully")
    public void user_login_successfully() {
    	Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed - user not logged in");;
    }
    
    @Then("user should see error message")
    public void user_should_see_error_message() {

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message not displayed for invalid login");
    }
    
}

