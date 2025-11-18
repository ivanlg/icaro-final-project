package com.ivanbazan.pages.opencart;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;
import com.ivanbazan.utils.opencart.UrlHelper;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("OPENCART_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        String myAccountPageURL = UrlHelper.getURL(this.baseURL, "account/account");
        this.webDriver.get(myAccountPageURL);
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.id("account-account"));
    }
}
