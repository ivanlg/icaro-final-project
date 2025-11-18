package stepdefinitions.opencart;

import io.cucumber.java.en.*;

import static org.testng.Assert.*;

import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.opencart.LoginPage;
import com.ivanbazan.pages.opencart.MyAccountPage;
import com.ivanbazan.utils.opencart.TestConfig;

public class LoginSteps {
    private LoginPage loginPage;
    private MyAccountPage myAccountPage;
    private WebDriver driver = Hooks.getDriver();

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() throws URISyntaxException {
        loginPage = new LoginPage(this.driver);
        loginPage.open();
    }

    @When("the user enters valid credentials")
    public void the_user_enters_valid_credentials() {
        loginPage.login(TestConfig.TEST_USER_EMAIL, TestConfig.TEST_USER_PASSWORD);
    }

    @When("the user enters invalid credentials")
    public void the_user_enters_invalid_credentials() {
        loginPage.login("invalidUser", "wrongPassword");
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
        assertTrue(loginPage.isSigningErrorShown(), "The error message was not displayed.");
    }

    @Then("the user should be redirected to the my account page")
    public void the_user_should_see_the_my_account_page() {
        myAccountPage = new MyAccountPage(this.driver);
        assertTrue(myAccountPage.isDisplayed(), "The user was not redirected to the my account page.");
    }
}
