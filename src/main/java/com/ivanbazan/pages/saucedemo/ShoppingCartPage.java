package com.ivanbazan.pages.saucedemo;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;

public class ShoppingCartPage extends BasePage {

    public ShoppingCartPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("SAUCEDEMO_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        this.webDriver.get(this.baseURL + "/cart.html");
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.cssSelector("[data-test='cart-contents-container']"));
    }

    public void removeItem(String itemName) {
        By removeButtonLocator = By.cssSelector("button[data-test='remove-" + itemName + "']");
        this.webDriver.findElement(removeButtonLocator).click();
    }

    public boolean isProductInShoppingCart(String itemName) {
        By productLocator = By.cssSelector("[data-test='remove-" + itemName + "']");
        return this.isElementVisible(productLocator);
    }
}
