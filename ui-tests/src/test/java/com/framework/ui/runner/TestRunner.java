package com.framework.ui.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features",
        //features = {"src/test/resources/features/register.feature","src/test/resources/features/login.feature"},
        glue = "com.framework.ui.stepdefinitions",
        		//tags = "not @invalidLogin",
        //tags = "@validLogin or @invalidLogin",
        //tags = "@validLogin",
        //tags = "@invalidLogin",
        tags = "@addToCart or @removeFromCart or @validLogin or @invalidLogin or @register",
        //tags = "@register",
        plugin = {"pretty"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
}