package stepDefinitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.junit.Assert;
import pageObjects.ProductListingPage;

public class CommonProductSteps {
    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @Given("^the shopper is on the Books product list$")
    public void openBooks() {
        products().openBooks();
        Assert.assertTrue("The Books product list should be open.", products().isBooksListOpen());
    }

    @When("^the shopper sorts products from low to high price$")
    public void sortLowToHigh() {
        products().sortLowToHigh();
    }

    @When("^the shopper sorts products from high to low price$")
    public void sortHighToLow() {
        products().sortHighToLow();
    }

    @Then("^the products are sorted from low to high price$")
    public void pricesGoUp() {
        Assert.assertTrue("Prices should go from low to high.", products().pricesAreSorted(true));
    }

    @Then("^the products are sorted from high to low price$")
    public void pricesGoDown() {
        Assert.assertTrue("Prices should go from high to low.", products().pricesAreSorted(false));
    }
}
