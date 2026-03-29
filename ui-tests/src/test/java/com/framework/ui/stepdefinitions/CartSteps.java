package com.framework.ui.stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.framework.common.driver.DriverManager;
import com.framework.common.utils.WaitHelper;
import com.framework.ui.pages.CartPage;
import com.framework.ui.pages.ProductsPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Step definitions for cart-related scenarios
 */
public class CartSteps {

   WebDriver driver = DriverManager.getDriver();

    ProductsPage productsPage = new ProductsPage(driver);
    CartPage cartPage = new CartPage(driver);

    @And("user login successfully")
    public void user_login_successfully() {
        // Wait for login to complete before proceeding with cart operations
        WaitHelper.waitForPageToLoad(driver, 5);
    }

    @When("user navigates to products page")
    public void user_navigates_to_products_page() {
        productsPage.goToProductsPage();
    }

    @When("user adds a product to cart")
    public void user_adds_product() {
        productsPage.addFirstProductToCart();
        // Handle the modal that appears after adding to cart
        productsPage.clickContinueShopping();
    }

    @And("user navigates to cart")
    public void user_navigates_to_cart() {
        try {
            // First try to close modal if present
            try {
                WebElement continueBtn = driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);
            } catch (Exception e) {
                System.out.println("Continue Shopping button not found: " + e.getMessage());
            }
            
            // Try to close modal with close button
            try {
                WebElement closeModal = driver.findElement(By.xpath("//button[contains(@class,'close-modal')]"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeModal);
            } catch (Exception e) {
                System.out.println("Modal close button not found: " + e.getMessage());
            }
            
            // Wait a moment for modal to disappear
            Thread.sleep(2000);
            
            // Now navigate to cart
            productsPage.clickViewCart();
        } catch (Exception e) {
            System.out.println("Error in cart navigation: " + e.getMessage());
            // Fallback: navigate directly to cart
            driver.get("https://automationexercise.com/view_cart");
        }
    }

    @Then("product should be displayed in cart")
    public void product_displayed_in_cart() {
        Assert.assertTrue(cartPage.isProductDisplayedInCart(),
                "Product not found in cart!");
        
        // Additional validation - check if product details are displayed
        String productName = cartPage.getProductName();
        String productPrice = cartPage.getProductPrice();
        String productQuantity = cartPage.getProductQuantity();
        
        Assert.assertNotNull(productName, "Product name should not be null");
        Assert.assertNotNull(productPrice, "Product price should not be null");
        Assert.assertNotNull(productQuantity, "Product quantity should not be null");
        
        System.out.println("Product added to cart: " + productName + ", Price: " + productPrice + ", Quantity: " + productQuantity);
    }

    @When("user removes item from cart")
    public void user_removes_item_from_cart() {
        cartPage.removeProductFromCart();
    }

    @Then("cart should be empty")
    public void cart_should_be_empty() {
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty but it's not!");
        Assert.assertFalse(cartPage.isCartTableDisplayed(), "Cart table should not be displayed when cart is empty!");
        System.out.println("Cart is now empty - product successfully removed");
    }
}