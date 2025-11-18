package com.ivanbazan.utils.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Centralized hooks logic for WebDriver lifecycle used by test step definition
 * hooks.
 */
public class HooksManager {
    private static WebDriver driver;

    // initialize driver if not already created
    public static synchronized void initDriver() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
    }

    // quit and clear driver
    public static synchronized void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static synchronized WebDriver getDriver() {
        return driver;
    }
}
