package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.CheckoutPage;

public class CommonCheckoutSteps {
    private CheckoutPage checkout() {
        return new CheckoutPage(ProductHooks.driver);
    }

    @Given("the shopper has a book in the cart")
    public void shopperHasBookInCart() {
        checkout().addFirstBookToCart();
        checkout().openCart();
    }

    @When("the shopper accepts the terms and continues to checkout")
    public void acceptTermsAndCheckout() {
        checkout().acceptTerms();
        checkout().clickCheckout();
    }

    @When("the shopper tries to continue without accepting the terms")
    public void tryCheckoutWithoutTerms() {
        checkout().leaveTermsUnchecked();
        checkout().clickCheckout();
    }
}
