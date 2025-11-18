package stepdefinitions.saucedemo;

import io.cucumber.java.en.*;

import static org.testng.Assert.*;

import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.saucedemo.InventoryPage;
import com.ivanbazan.pages.saucedemo.ShoppingCartPage;

public class ShoppingCartSteps {
    private final WebDriver driver;
    private final InventoryPage inventoryPage;
    private final ShoppingCartPage shoppingCartPage;

    public ShoppingCartSteps() {
        this.driver = Hooks.getDriver();
        this.inventoryPage = new InventoryPage(this.driver);
        this.shoppingCartPage = new ShoppingCartPage(this.driver);
    }

    @When("the user adds the item {string} to the shopping cart")
    public void the_user_adds_an_item_to_the_shopping_cart(String item) throws URISyntaxException {
        inventoryPage.open();
        assertTrue(inventoryPage.isDisplayed(), "The inventory page is not displayed.");

        inventoryPage.addItem(item);
    }

    @When("the user removes the item {string} from the shopping cart")
    public void the_user_removes_the_item_from_the_shopping_cart(String item) throws URISyntaxException {
        shoppingCartPage.open();
        assertTrue(shoppingCartPage.isDisplayed(), "The shopping cart page is not displayed.");

        shoppingCartPage.removeItem(item);
    }

    @Then("the item {string} should not appear in the shopping cart")
    public void the_item_should_not_appear_in_the_shopping_cart(String item)
            throws URISyntaxException {

        shoppingCartPage.open();
        assertFalse(shoppingCartPage.isProductInShoppingCart(item),
                "The product was still found in the shopping cart after removal.");
    }

    @Then("the item {string} should appear in the shopping cart")
    public void the_item_should_appear_in_the_shopping_cart(String item)
            throws URISyntaxException {
        shoppingCartPage.open();
        assertTrue(shoppingCartPage.isProductInShoppingCart(item),
                "The product was not found in the shopping cart.");
    }
}
