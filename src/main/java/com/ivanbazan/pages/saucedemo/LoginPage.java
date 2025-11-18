package com.ivanbazan.pages.saucedemo;

import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.ivanbazan.pages.common.BasePage;
import com.ivanbazan.utils.common.AppConfig;

public class LoginPage extends BasePage {
    private By usernameLocator = By.cssSelector("[data-test='username']");
    private By passwordLocator = By.cssSelector("[data-test='password']");
    private By submitBtnLocator = By.cssSelector("[data-test='login-button']");

    public LoginPage(WebDriver webDriver) {
        super(webDriver, AppConfig.getInstance().get("SAUCEDEMO_BASE_URL"));
    }

    @Override
    public void open() throws URISyntaxException {
        this.webDriver.get(this.baseURL);
    }

    @Override
    public boolean isDisplayed() {
        return this.isElementVisible(By.cssSelector("[data-test='login-container']"));
    }

    public void setUsername(String username) {
        wait.until(ExpectedConditions.presenceOfElementLocated(this.usernameLocator))
                .sendKeys(username);
    }

    public void setPassword(String password) {
        wait.until(ExpectedConditions.presenceOfElementLocated(this.passwordLocator))
                .sendKeys(password);
    }

    public void submit() {
        this.webDriver.findElement(this.submitBtnLocator).click();
    }

    public void login(String username, String password) {
        this.setUsername(username);
        this.setPassword(password);
        this.submit();
    }

    public boolean isSigningErrorShown() {
        By errorLocator = By.cssSelector("[data-test='error']");
        return this.isElementVisible(errorLocator);
    }
}
