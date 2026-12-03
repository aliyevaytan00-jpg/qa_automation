package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import org.junit.Assert;
import pageObjects.CheckoutPage;

import java.util.List;
import java.util.Map;

public class TC005GuestCheckoutOptionsSteps {
    private CheckoutPage checkout() {
        return new CheckoutPage(ProductHooks.driver);
    }

    @Then("these checkout options are shown:")
    public void checkoutOptionsAreShown(DataTable table) {
        List<Map<String, String>> options = table.asMaps(String.class, String.class);
        for (Map<String, String> row : options) {
            String option = row.get("option");
            if ("Guest checkout".equalsIgnoreCase(option)) {
                Assert.assertTrue("Guest checkout should be available.", checkout().guestOptionIsVisible());
            } else if ("Registration".equalsIgnoreCase(option)) {
                Assert.assertTrue("Registration should be available.", checkout().registrationOptionIsVisible());
            } else if ("Login".equalsIgnoreCase(option)) {
                Assert.assertTrue("Login should be available.", checkout().loginOptionIsVisible());
            } else {
                Assert.fail("Unknown checkout option in the feature: " + option);
            }
        }
    }
}
