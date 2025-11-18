package com.ivanbazan.pages.saucedemo;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;

public class InventoryPage extends BasePage {

    public InventoryPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("SAUCEDEMO_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        this.webDriver.get(this.baseURL + "/inventory.html");
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.cssSelector("[data-test='inventory-container']"));
    }

    public void addItem(String productName) {
        By addToCartBtnLocator = By.cssSelector("[data-test='add-to-cart-" + productName + "']");
        this.webDriver.findElement(addToCartBtnLocator).click();
    }
}
