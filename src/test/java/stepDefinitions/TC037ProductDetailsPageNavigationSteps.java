package stepDefinitions;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.junit.Assert;
import pageObjects.ProductListingPage;

public class TC037ProductDetailsPageNavigationSteps {
    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @When("^the shopper opens the Fiction product by its name$")
    public void openFictionByName() {
        products().openProductByName("Fiction");
    }

    @Then("^the Fiction product details page is shown$")
    public void fictionDetailsAreShown() {
        Assert.assertEquals("Fiction", products().detailsName());
    }

    @When("^the shopper returns to the Books product list$")
    public void returnToBooks() {
        products().openBooks();
        Assert.assertTrue(products().isBooksListOpen());
    }

    @When("^the shopper opens the Fiction product by its image$")
    public void openFictionByImage() {
        products().openProductByImage("Fiction");
    }
}
