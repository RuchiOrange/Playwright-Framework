package com.portfolio.playwright.steps;
import com.microsoft.playwright.Page;
import com.portfolio.playwright.config.ConfigReader;
import com.portfolio.playwright.driver.BrowserManager;
import com.portfolio.playwright.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;
public class ShoppingSteps {
    private Page page() { return BrowserManager.page(); }
    private LoginPage login() { return new LoginPage(page()); }
    private ProductsPage products() { return new ProductsPage(page()); }
    @Given("user opens the SauceDemo website")
    public void userOpensWebsite() {
        login().navigate(ConfigReader.get("baseUrl", "https://www.saucedemo.com/"));
    }
    @When("user logs in with username {string} and password {string}")
    public void userLogsIn(String username, String password) { login().login(username, password); }
    @Then("products page should be displayed")
    public void productsPageDisplayed() { Assert.assertTrue(products().isLoaded(), "Products page should be visible after login"); }
    @Then("login error should contain {string}")
    public void loginErrorShouldContain(String expected) { Assert.assertTrue(login().errorText().contains(expected), "Expected login error to contain: "+expected); }
    @When("user adds {string} to cart")
    public void userAddsProduct(String product) { products().addProduct(product); }
    @Then("cart badge should show {int} item")
    public void cartBadgeShows(int count) { Assert.assertEquals(products().cartBadgeCount(), count); }
    @When("user opens the cart")
    public void userOpensCart() { products().openCart(); }
    @Then("cart should contain {string}")
    public void cartContainsProduct(String product) { Assert.assertTrue(new CartPage(page()).containsProduct(product), "Cart should contain "+product); }
    @When("user proceeds to checkout and enters {string} {string} and postal code {string}")
    public void userChecksOut(String first, String last, String zip) { CartPage cart=new CartPage(page()); cart.checkout(); new CheckoutPage(page()).enterCustomerDetails(first,last,zip); }
    @When("user completes the order")
    public void userCompletesOrder() { new CheckoutPage(page()).finishOrder(); }
    @Then("order confirmation should display {string}")
    public void orderConfirmation(String expected) { Assert.assertEquals(new CheckoutPage(page()).confirmationText(), expected); }
}
