package com.ivanbazan.pages.opencart;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;
import com.ivanbazan.utils.opencart.ProductHelper;
import com.ivanbazan.utils.opencart.UrlHelper;

public class ShoppingCartPage extends BasePage {

    public ShoppingCartPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("OPENCART_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        String wishListPageURL = UrlHelper.getURL(this.baseURL, "checkout/cart");
        this.webDriver.get(wishListPageURL);
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.id("checkout-cart"));
    }

    public boolean isProductInShoppingCart(String itemName) {
        String productId = ProductHelper.getProductId(itemName);
        By productLocator = By.xpath(String.format(
                "//div[@id='checkout-cart']//table//a[contains(@href, 'product_id=%s')]",
                productId));
        return this.isElementPresent(productLocator);
    }

    public void removeItemFromCart(String itemName) {
        String productId = ProductHelper.getProductId(itemName);
        By removeButtonLocator = By.xpath(String.format(
                "//div[@id='checkout-cart']//table//a[contains(@href, 'product_id=%s')]/../..//button[@data-original-title='Remove']",
                productId));
        WebElement removeButton = wait.until(ExpectedConditions.elementToBeClickable(removeButtonLocator));
        removeButton.click();
    }
}
