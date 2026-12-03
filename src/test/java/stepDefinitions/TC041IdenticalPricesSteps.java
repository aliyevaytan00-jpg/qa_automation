package stepDefinitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import pageObjects.ProductListingPage;

import java.util.Map;

public class TC041IdenticalPricesSteps {
    private Map<String, Integer> originalProducts;

    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @Given("^at least two products have the same price$")
    public void identicalPricesExist() {
        Assert.assertTrue("At least two products should have the same price.",
                products().countProductsWithSamePrice() >= 2);
        originalProducts = products().productNameCounts();
    }

    @Then("^the product list has not changed$")
    public void productListIsUnchanged() {
        Assert.assertEquals("No product should be missing or repeated after sorting.",
                originalProducts, products().productNameCounts());
    }
}
