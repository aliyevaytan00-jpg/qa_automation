package stepDefinitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import org.junit.Assert;
import pageObjects.ProductListingPage;

public class TC042DiscountedProductsSteps {
    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @Given("^the Health Book and Fiction products have a discount$")
    public void discountedProductsExist() {
        Assert.assertTrue("Health Book and Fiction should both show a discount.",
                products().hasDiscountsFor("Health Book", "Fiction"));
    }

    @Then("^products are sorted by their current selling price from low to high$")
    public void sellingPricesGoUp() {
        Assert.assertTrue("Current selling prices should go from low to high.",
                products().pricesAreSorted(true));
    }

    @Then("^products are sorted by their current selling price from high to low$")
    public void sellingPricesGoDown() {
        Assert.assertTrue("Current selling prices should go from high to low.",
                products().pricesAreSorted(false));
    }
}
