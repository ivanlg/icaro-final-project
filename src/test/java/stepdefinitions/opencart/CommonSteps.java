package stepdefinitions.opencart;

import io.cucumber.java.en.Given;
import static org.testng.Assert.assertTrue;
import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.opencart.LoginPage;
import com.ivanbazan.pages.opencart.MyAccountPage;
import com.ivanbazan.utils.opencart.TestConfig;

public class CommonSteps {
    private final LoginPage loginPage;
    private final MyAccountPage myAccountPage;
    private final WebDriver driver;

    public CommonSteps() {
        this.driver = Hooks.getDriver();
        this.loginPage = new LoginPage(this.driver);
        this.myAccountPage = new MyAccountPage(this.driver);
    }

    @Given("the user is logged in")
    public void the_user_is_logged_in() throws URISyntaxException {
        loginPage.open();
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);
        assertTrue(myAccountPage.isDisplayed(), "The user was not redirected to the my account page.");
    }
}
