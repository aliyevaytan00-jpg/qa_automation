package stepDefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import pageObjects.CheckoutPage;

public class TC010TermsRequiredSteps {
    @Then("the site asks the shopper to accept the terms")
    public void siteAsksForTermsAcceptance() {
        CheckoutPage checkout = new CheckoutPage(ProductHooks.driver);
        Assert.assertTrue("The terms warning should be visible.", checkout.termsWarningIsVisible());
    }
}
