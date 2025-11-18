package com.ivanbazan.pages.opencart;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;
import com.ivanbazan.utils.opencart.ProductHelper;
import com.ivanbazan.utils.opencart.UrlHelper;

public class WishListPage extends BasePage {

    public WishListPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("OPENCART_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        String wishListPageURL = UrlHelper.getURL(this.baseURL, "account/wishlist");
        this.webDriver.get(wishListPageURL);
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.id("account-wishlist"));
    }

    public boolean isProductInWishlist(String itemName) {
        String productId = ProductHelper.getProductId(itemName);
        By productLocator = By.xpath(String.format(
                "//div[@id='account-wishlist']//table//a[contains(@href, 'product_id=%s')]",
                productId));
        return this.isElementPresent(productLocator);
    }

    public void removeProductFromWishlist(String itemName) {
        String productId = ProductHelper.getProductId(itemName);
        By removeButtonLocator = By.xpath(String.format(
                "//a[@data-original-title='Remove' and contains(@href, 'remove=%s')]",
                productId));
        wait.until(ExpectedConditions.elementToBeClickable(removeButtonLocator)).click();
    }

    public boolean isWishlistSuccessfulModificationAlertDisplayed() {
        By successAlert = By
                .xpath("//div[contains(@class,'alert-success') and contains(., 'Success: You have modified')]");
        return this.isElementVisible(successAlert);
    }
}
