package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageObjects.ProductListingPage;

public class TC037ProductDetailsPageNavigationSteps {
    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @When("^the shopper opens the (.+) product by its (name|image)$")
    public void openProductByLink(String productName, String linkType) {
        if ("name".equals(linkType)) {
            products().openProductByName(productName);
        } else {
            products().openProductByImage(productName);
        }
    }

    @Then("^the (.+) product details page is shown$")
    public void productDetailsAreShown(String productName) {
        Assert.assertEquals(productName, products().detailsName());
    }
}
