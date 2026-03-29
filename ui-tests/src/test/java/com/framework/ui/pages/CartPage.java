package com.framework.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage {
	//constructor
	public CartPage(WebDriver driver) {
		super(driver);
	}

    // Locators
    By cartProduct = By.xpath("//td[@class='cart_description']");
    By cartProductName = By.xpath("//td[@class='cart_description']/h4/a");
    By cartProductPrice = By.xpath("//td[@class='cart_price']/p");
    By cartProductQuantity = By.xpath("//td[@class='cart_quantity']/button");
    By cartTotal = By.xpath("//td[@class='cart_total']/p");
    By emptyCartMessage = By.xpath("//b[contains(text(),'Cart is empty!')]");
    By deleteButton = By.xpath("//a[@class='cart_quantity_delete']");
    By cartTable = By.xpath("//table[@id='cart_summary']");

    public boolean isProductDisplayedInCart() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cartProduct)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductName() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement productElement = wait.until(ExpectedConditions.visibilityOfElementLocated(cartProductName));
            return productElement.getText();
        } catch (Exception e) {
            return null;
        }
    }

    public String getProductPrice() {
        try {
            return driver.findElement(cartProductPrice).getText();
        } catch (Exception e) {
            return null;
        }
    }

    public String getProductQuantity() {
        try {
            return driver.findElement(cartProductQuantity).getAttribute("value");
        } catch (Exception e) {
            return null;
        }
    }

    public boolean isCartEmpty() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void removeProductFromCart() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement deleteBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(deleteButton)
            );
            
            // Scroll to the delete button to ensure it's visible
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deleteBtn);
            
            // Wait a moment for scroll to complete
            Thread.sleep(500);
            
            deleteBtn.click();
            
            // Wait for the product to be removed
            wait.until(ExpectedConditions.invisibilityOfElementLocated(deleteButton));
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to remove product from cart: " + e.getMessage());
        }
    }

    public boolean isCartTableDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTable)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}