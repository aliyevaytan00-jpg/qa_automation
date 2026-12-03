package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageObjects.ProductListingPage;

public class TC038ProductNameAndPriceConsistencySteps {
    private String listName;
    private String listPrice;

    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @When("^the shopper opens the (.+) product details$")
    public void openProductDetails(String productName) {
        listName = productName;
        listPrice = products().listPrice(listName);
        products().openProductByName(listName);
    }

    @Then("^the product name matches the list$")
    public void productNameMatches() {
        Assert.assertEquals(listName, products().detailsName());
    }

    @Then("^the product price matches the list$")
    public void productPriceMatches() {
        Assert.assertEquals(priceText(listPrice), priceText(products().detailsPrice()));
    }

    private String priceText(String price) {
        return price.replaceAll("[^0-9.,]", "").replace(',', '.');
    }
}
