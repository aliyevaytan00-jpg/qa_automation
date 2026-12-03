package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.datatable.DataTable;
import org.junit.Assert;
import pageObjects.ProductListingPage;

import java.util.List;
import java.util.Map;

public class TC042DiscountedProductsSteps {
    private ProductListingPage products() {
        return new ProductListingPage(ProductHooks.driver);
    }

    @Given("these products have discounts:")
    public void discountedProductsExist(DataTable table) {
        List<String> names = table.asMaps(String.class, String.class).stream()
                .map(row -> row.get("product")).toList();
        Assert.assertTrue("All listed products should show a discount.",
                products().hasDiscountsFor(names.toArray(new String[0])));
    }
}
