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

    @Then("the cart shows a quantity limit warning")
    public void quantityLimitWarningIsShown() {
        Assert.assertEquals("The quantity should remain 101.", "101", cart().firstProductQuantity());
        Assert.assertTrue("A warning about the quantity limit should be visible.",
                cart().quantityWarningIsVisible());
    }

    @Then("checkout is blocked and the shopper stays in the cart")
    public void checkoutIsBlocked() {
        Assert.assertTrue("Checkout should not continue with 101 items.", cart().checkoutIsBlocked());
    }
}
