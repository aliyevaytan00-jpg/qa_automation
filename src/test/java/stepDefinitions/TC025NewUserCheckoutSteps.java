package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageObjects.OrderCheckoutPage;
import pageObjects.RegistrationPage;

public class TC025NewUserCheckoutSteps {
    private OrderCheckoutPage orderCheckout() {
        return new OrderCheckoutPage(ProductHooks.driver);
    }

    @When("the shopper registers a new account and returns to checkout")
    public void registerAndReturnToCheckout() {
        new RegistrationPage(ProductHooks.driver).registerFromCheckoutAndReturnToCheckout();
    }

    @When("the shopper selects shipping and payment methods and confirms the order")
    public void selectMethodsAndConfirmOrder() {
        orderCheckout().continueFromShippingAddress();
        orderCheckout().selectShippingAndPaymentMethods();
        orderCheckout().continuePaymentInfoAndConfirm();
    }

    @Then("the order confirmation is shown")
    public void orderConfirmationIsShown() {
        Assert.assertTrue("The order confirmation should be visible.",
                orderCheckout().orderConfirmationIsVisible());
    }
}
