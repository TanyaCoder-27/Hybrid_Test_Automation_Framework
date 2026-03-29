package com.framework.ui.stepdefinitions;

import org.testng.Assert;

import com.framework.common.driver.DriverManager;
import com.framework.common.utils.ExcelUtils;
import com.framework.ui.pages.SignupPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class SignupSteps {
	 //getDriver() is method in common driver manager to get current driver instance
	//getDriver() is method in common driver manager to get current driver instance	
    SignupPage signupPage;
    String email;
    String password;
    String name;
    
    @Given("user is on signup page")
    public void user_is_on_signup_page() {
    	signupPage = new SignupPage(DriverManager.getDriver());

    	signupPage.openSignupPage();
    }
    @When("user enters name and email")
    public void user_enters_name_and_email() {
    	//autogenerate unique name and email
    	name = "User" + System.currentTimeMillis();		
        email = "user" + System.currentTimeMillis() + "@gmail.com";
        
        //TestData.email = email;
        //TestData.password = password;
        signupPage.enterNameAndEmail(name, email);

        
    }

    @When("user completes registration form")
    public void user_completes_registration_form() {
    	password = "Pass@" + System.currentTimeMillis();
        signupPage.fillRegistrationForm(password);
    }

    @Then("account should be created successfully")
    public void account_created() {
        Assert.assertTrue(signupPage.isAccountCreated(), "Account not created!");
     // ✅ STORE IN EXCEL
        String path = "src/test/resources/testdata/loginData.xlsx";

        ExcelUtils.setCellData(path, "Sheet1", 1, 0, email);
        ExcelUtils.setCellData(path, "Sheet1", 1, 1, password);
    }
}