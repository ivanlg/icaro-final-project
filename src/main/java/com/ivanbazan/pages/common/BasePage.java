package com.ivanbazan.pages.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ivanbazan.utils.common.AppConfig;

import java.net.URISyntaxException;
import java.time.Duration;

public abstract class BasePage {
    protected WebDriver webDriver;
    protected WebDriverWait wait;
    protected String baseURL;
    protected int timeout;

    protected BasePage(WebDriver webDriver, String baseURL) {
        this.baseURL = baseURL;
        this.timeout = Integer.parseInt(AppConfig.getInstance().get("TIMEOUT"));

        this.webDriver = webDriver;
        this.wait = new WebDriverWait(this.webDriver, Duration.ofSeconds(this.timeout));
    }

    protected abstract void open() throws URISyntaxException;

    protected abstract boolean isDisplayed();

    /**
     * Check if an element is visible on the page.
     * 
     * @param locator By locator of the element
     * @return true if visible, false if not found or not visible
     */
    protected boolean isElementVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if an element is present in the DOM (even if hidden).
     * 
     * @param locator By locator of the element
     * @return true if present, false if not found
     */
    protected boolean isElementPresent(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
