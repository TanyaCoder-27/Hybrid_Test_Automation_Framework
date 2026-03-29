package com.framework.ui.pages;

import org.openqa.selenium.*;
import com.framework.common.utils.ConfigReader;
import com.framework.common.utils.WaitHelper;

public class ProductsPage extends BasePage {
	//constructor
	public ProductsPage(WebDriver driver) {
		super(driver);
	}
	
    // Locators
    By productsLink = By.xpath("//a[contains(text(),'Products')]");
    By firstAddToCartBtn = By.xpath("(//a[contains(text(),'Add to cart')])[1]");
    By viewCartBtn = By.xpath("//u[contains(text(),'View Cart')]");
    By continueShoppingBtn = By.xpath("//button[contains(text(),'Continue Shopping')]");

    public void openWebsite() {
        driver.get(ConfigReader.get("base.url"));
        // Wait for page to load completely
        WaitHelper.waitForTitleContains(driver, "Automation Exercise", 10);
    }

    public void goToProductsPage() {
        WaitHelper.waitForElementToBeClickable(driver, productsLink, 10);
        driver.findElement(productsLink).click();
    }

    public void addFirstProductToCart() {
        WaitHelper.waitForElementToBeClickable(driver, firstAddToCartBtn, 10);
        WebElement addBtn = driver.findElement(firstAddToCartBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);
    }

    public void clickViewCart() {
        try {
            WaitHelper.waitForElementToBeVisible(driver, viewCartBtn, 10);
            WebElement viewCart = driver.findElement(viewCartBtn);
            viewCart.click();
        } catch (Exception e) {
            // Handle ad interference by trying JavaScript click
            try {
                WebElement viewCart = driver.findElement(viewCartBtn);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewCart);
            } catch (Exception jsEx) {
                System.out.println("View Cart button not accessible: " + jsEx.getMessage());
                // Try alternative approach - navigate directly to cart
                driver.get(ConfigReader.get("base.url") + "/view_cart");
            }
        }
    }

    public void clickContinueShopping() {
        try {
            WaitHelper.waitForElementToBeClickable(driver, continueShoppingBtn, 5);
            WebElement continueBtn = driver.findElement(continueShoppingBtn);
            continueBtn.click();
        } catch (Exception e) {
            // Continue shopping button might not be present if modal doesn't appear
            System.out.println("Continue shopping button not found or not clickable: " + e.getMessage());
            // Try to close modal if present
            try {
                WebElement closeButton = driver.findElement(By.xpath("//button[contains(@class,'close-modal')]"));
                closeButton.click();
            } catch (Exception closeEx) {
                // Modal might not be present, continue
                System.out.println("Modal close button not found: " + closeEx.getMessage());
            }
        }
    }
}