package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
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

    @When("^the shopper sorts products from (low to high|high to low) price$")
    public void sortProducts(String direction) {
        products().sortByPrice(direction);
    }

    @Then("^the products are sorted from (low to high|high to low) price$")
    public void pricesAreSorted(String direction) {
        boolean ascending = "low to high".equals(direction);
        Assert.assertTrue("Prices should be sorted from " + direction + ".",
                products().pricesAreSorted(ascending));
    }
}
