package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageObjects.ShoppingCartPage;

public class TC020CartQuantityLimitSteps {
    private ShoppingCartPage cart() {
        return new ShoppingCartPage(ProductHooks.driver);
    }

    @When("the shopper changes the product quantity to {int} and updates the cart")
    public void changeQuantityAndUpdate(int quantity) {
        cart().setFirstProductQuantity(quantity);
        cart().updateCart();
    }

    @Then("the cart quantity is {int}")
    public void cartQuantityIs(int quantity) {
        Assert.assertEquals("The cart should keep the requested quantity.",
                String.valueOf(quantity), cart().firstProductQuantity());
    }

    @Then("the checkout page is shown")
    public void checkoutPageIsShown() {
        Assert.assertTrue("The shopper should reach the checkout page.", cart().checkoutPageIsOpen());
    }
}
