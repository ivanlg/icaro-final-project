package stepdefinitions;

import io.cucumber.java.en.*;
import io.cucumber.java.lu.an;

import static org.testng.Assert.*;

import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.ProductCategoryPage;
import com.ivanbazan.pages.ShoppingCartPage;

public class ShoppingCartSteps {
    private final WebDriver driver;
    private final ProductCategoryPage productCategoryPage;
    private final ShoppingCartPage shoppingCartPage;

    public ShoppingCartSteps() {
        this.driver = Hooks.getDriver();
        this.productCategoryPage = new ProductCategoryPage(this.driver);
        this.shoppingCartPage = new ShoppingCartPage(this.driver);
    }

    @When("the user adds an item {string} from the {string} category to the shopping cart")
    public void the_user_adds_an_item_from_the_category_to_the_shopping_cart(String productName, String category)
            throws URISyntaxException {
        productCategoryPage.openCategory(category);
        assertTrue(productCategoryPage.isDisplayed(), "The product category page is not displayed.");

        productCategoryPage.cartAdd(productName);
        assertTrue(productCategoryPage.isSuccessAlertDisplayed(),
                "The success alert for adding to the shopping cart is not displayed.");
    }

    @When("the user removes the item {string} from the shopping cart")
    public void the_user_removes_the_item_from_the_shopping_cart(String itemName) throws URISyntaxException {
        shoppingCartPage.open();
        assertTrue(shoppingCartPage.isDisplayed(), "The shopping cart page is not displayed.");

        shoppingCartPage.removeItemFromCart(itemName);
    }

    @Then("the item {string} should not appear in the shopping cart")
    public void the_item_should_not_appear_in_the_shopping_cart(String itemName)
            throws URISyntaxException, InterruptedException {

        /*
         * When an item is removed from the cart, some delay might be needed to reflect
         * the changes. If we remove this sleep, the test might fail intermittently.
         */
        Thread.sleep(1000);

        shoppingCartPage.open();
        assertFalse(shoppingCartPage.isProductInShoppingCart(itemName),
                "The product was still found in the shopping cart after removal.");
    }

    @Then("the item {string} should appear in the shopping cart")
    public void the_item_should_appear_in_the_shopping_cart(String itemName)
            throws URISyntaxException {
        shoppingCartPage.open();
        assertTrue(shoppingCartPage.isProductInShoppingCart(itemName),
                "The product was not found in the shopping cart.");
    }
}
