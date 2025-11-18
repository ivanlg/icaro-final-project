package stepdefinitions.saucedemo;

import io.cucumber.java.en.Given;
import static org.testng.Assert.assertTrue;
import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.saucedemo.LoginPage;
import com.ivanbazan.utils.saucedemo.TestConfig;
import com.ivanbazan.pages.saucedemo.InventoryPage;

public class CommonSteps {
    private final LoginPage loginPage;
    private final InventoryPage inventoryPage;
    private final WebDriver driver;

    public CommonSteps() {
        this.driver = Hooks.getDriver();
        this.loginPage = new LoginPage(this.driver);
        this.inventoryPage = new InventoryPage(this.driver);
    }

    @Given("the user is logged in")
    public void the_user_is_logged_in() throws URISyntaxException {
        loginPage.open();
        loginPage.login(TestConfig.TEST_USER_NAME, TestConfig.TEST_USER_PASSWORD);
        assertTrue(inventoryPage.isDisplayed(), "The user was not redirected to the inventory page.");
    }
}
