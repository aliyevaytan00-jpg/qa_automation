package stepDefinitions;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.junit.Assert;
import pageObjects.ProductListingPage;

import java.util.Map;

public class TC043ProductListConsistencySteps {
    private Map<String, Integer> originalProducts;

    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @When("^the shopper saves the product names in the list$")
    public void saveProductNames() {
        originalProducts = products().productNameCounts();
        Assert.assertFalse("The Books list should contain products.", originalProducts.isEmpty());
    }

    @Then("^the product names are unchanged$")
    public void productNamesAreUnchanged() {
        Assert.assertEquals("The same products should remain after sorting.",
                originalProducts, products().productNameCounts());
    }
}
