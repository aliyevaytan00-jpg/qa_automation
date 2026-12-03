package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LoginPage;
import pageObjects.CheckoutPage;
import pageObjects.RegistrationPage;
import pageObjects.TestCredentials;

public class CommonCheckoutSteps {
    private CheckoutPage checkout() {
        return new CheckoutPage(ProductHooks.driver);
    }

    @Given("the shopper is logged in")
    public void shopperIsLoggedIn() {
        if (TestCredentials.hasConfiguredAccount()) {
            new LoginPage(ProductHooks.driver).loginWithTestAccount();
        } else {
            new RegistrationPage(ProductHooks.driver).registerNewLoggedInUser();
        }
    }

    @Given("the shopper has a book in the cart")
    public void shopperHasBookInCart() {
        checkout().addFirstBookToCart();
        checkout().openCart();
    }

    @When("the shopper adds the current product to the cart")
    public void addCurrentProductToCart() {
        checkout().addCurrentProductToCart();
    }

    @When("the shopper opens the shopping cart")
    public void openShoppingCart() {
        checkout().openCart();
    }

    @When("the shopper accepts the terms")
    public void acceptTerms() {
        checkout().acceptTerms();
    }

    @When("the shopper clicks checkout")
    public void clickCheckout() {
        checkout().clickCheckout();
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
