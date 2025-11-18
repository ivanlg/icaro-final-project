package stepdefinitions.saucedemo;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.WebDriver;

import com.ivanbazan.utils.common.HooksManager;

public class Hooks {
    @Before
    public void setup() {
        HooksManager.initDriver();
    }

    @After
    public void teardown() {
        HooksManager.quitDriver();
    }

    public static WebDriver getDriver() {
        return HooksManager.getDriver();
    }
}
