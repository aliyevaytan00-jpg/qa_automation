package stepDefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import pageObjects.CheckoutPage;

public class TC005GuestCheckoutOptionsSteps {
    private CheckoutPage checkout() {
        return new CheckoutPage(ProductHooks.driver);
    }

    @Then("guest checkout, registration, and login options are shown")
    public void checkoutOptionsAreShown() {
        Assert.assertTrue("Guest checkout should be available.", checkout().guestOptionIsVisible());
        Assert.assertTrue("Registration should be available.", checkout().registrationOptionIsVisible());
        Assert.assertTrue("Login should be available.", checkout().loginOptionIsVisible());
    }
}
