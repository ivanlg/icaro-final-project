package com.ivanbazan.pages.opencart;

import java.net.URISyntaxException;

import org.apache.http.client.utils.URIBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;
import com.ivanbazan.utils.opencart.CategoryPathHelper;
import com.ivanbazan.utils.opencart.ProductHelper;
import com.ivanbazan.utils.opencart.UrlHelper;

public class ProductCategoryPage extends BasePage {

    public ProductCategoryPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("OPENCART_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        String productCategoryPageURL = UrlHelper.getURL(this.baseURL, "product/category");
        this.webDriver.get(productCategoryPageURL);
    }

    public void openCategory(String category) throws URISyntaxException {
        String productCategoryPageURL = UrlHelper.getURL(this.baseURL, "product/category");

        URIBuilder categoryURL = new URIBuilder(productCategoryPageURL)
                .addParameter("path", CategoryPathHelper.getPath(category));

        this.webDriver.get(categoryURL.toString());
    }

    public void cartAdd(String productName) {
        String productId = ProductHelper.getProductId(productName);

        if (productId == null) {
            throw new IllegalArgumentException("Unknown product: " + productName);
        }

        By cartButton = By.xpath(String.format(
                "//div[@class='product-thumb'][.//a[contains(@href, 'product_id=%s')]]//button[.//span[text()='Add to Cart']]",
                productId));
        wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
    }

    public void wishListAdd(String productName) {
        String productId = ProductHelper.getProductId(productName);

        if (productId == null) {
            throw new IllegalArgumentException("Unknown product: " + productName);
        }

        By wishListButton = By.xpath(String.format(
                "//div[@class='product-thumb'][.//a[contains(@href, 'product_id=%s')]]//button[@data-original-title='Add to Wish List']",
                productId));
        wait.until(ExpectedConditions.elementToBeClickable(wishListButton)).click();
    }

    public boolean isSuccessAlertDisplayed() {
        By successAlert = By
                .xpath("//div[contains(@class,'alert-success') and contains(., 'Success: You have added')]");
        return this.isElementVisible(successAlert);
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.id("product-category"));
    }
}
