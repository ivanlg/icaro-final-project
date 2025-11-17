package stepdefinitions;

import io.cucumber.java.en.*;
import io.cucumber.java.lu.an;
import io.cucumber.java.lu.a.as;

import static org.testng.Assert.*;

import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;

import com.ivanbazan.pages.ProductCategoryPage;
import com.ivanbazan.pages.WishListPage;

public class WishListSteps {
    private final WebDriver driver;
    private final ProductCategoryPage productCategoryPage;
    private final WishListPage wishListPage;

    public WishListSteps() {
        this.driver = Hooks.getDriver();
        this.productCategoryPage = new ProductCategoryPage(this.driver);
        this.wishListPage = new WishListPage(this.driver);
    }

    @When("the user adds an item {string} from the {string} category to the wish list")
    public void the_user_adds_an_item_from_the_category_to_the_wish_list(String itemName, String category)
            throws URISyntaxException {
        productCategoryPage.openCategory(category);
        assertTrue(productCategoryPage.isDisplayed(),
                "The product category page is not displayed.");

        productCategoryPage.wishListAdd(itemName);
        assertTrue(productCategoryPage.isSuccessAlertDisplayed(),
                "The success alert for adding to wish list was not displayed.");
    }

    @When("the user removes the item {string} from the wish list")
    public void the_user_removes_the_item_from_the_wish_list(String itemName) throws URISyntaxException {
        wishListPage.open();
        assertTrue(wishListPage.isDisplayed(), "The wish list page is not displayed.");

        wishListPage.removeProductFromWishlist(itemName);
        assertTrue(wishListPage.isWishlistSuccessfulModificationAlertDisplayed(),
                "The success alert for modifying the wish list was not displayed.");
    }

    @Then("the item {string} should appear in the wish list")
    public void the_item_should_appear_in_the_wish_list(String itemName) throws URISyntaxException {
        wishListPage.open();
        assertTrue(wishListPage.isProductInWishlist(itemName), "The product was not found in the wish list.");
    }

    @Then("the item {string} should not appear in the wish list")
    public void the_item_should_not_appear_in_the_wish_list(String itemName) throws URISyntaxException {
        wishListPage.open();
        assertFalse(wishListPage.isProductInWishlist(itemName), "The product was still found in the wish list.");
    }
}
