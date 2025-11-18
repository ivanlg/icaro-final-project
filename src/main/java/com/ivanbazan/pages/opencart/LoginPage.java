package com.ivanbazan.pages.opencart;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;
import com.ivanbazan.utils.opencart.UrlHelper;

public class LoginPage extends BasePage {
    private By emailLocator = By.id("input-email");
    private By passwordLocator = By.id("input-password");
    private By submitBtnLocator = By.cssSelector("input[type='submit']");

    public LoginPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("OPENCART_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        String loginURL = UrlHelper.getURL(this.baseURL, "account/login");
        this.webDriver.get(loginURL);
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.id("account-login"));
    }

    public void setEmail(String email) {
        wait.until(ExpectedConditions.presenceOfElementLocated(this.emailLocator))
                .sendKeys(email);
    }

    public void setPassword(String password) {
        wait.until(ExpectedConditions.presenceOfElementLocated(this.passwordLocator))
                .sendKeys(password);
    }

    public void submit() {
        this.webDriver.findElement(this.submitBtnLocator).click();
    }

    public void login(String email, String password) {
        this.setEmail(email);
        this.setPassword(password);
        this.submit();
    }

    public boolean isSigningErrorShown() {
        By errorLocator = By.cssSelector("#account-login > div.alert.alert-danger.alert-dismissible");
        return this.isElementVisible(errorLocator);
    }
}
