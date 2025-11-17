package com.ivanbazan.pages;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ivanbazan.utils.UrlHelper;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver webDriver) {
        super(webDriver);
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
