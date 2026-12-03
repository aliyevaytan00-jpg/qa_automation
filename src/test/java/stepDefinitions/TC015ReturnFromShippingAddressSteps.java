package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import org.junit.Assert;
import pageObjects.CheckoutAddressPage;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class TC015ReturnFromShippingAddressSteps {
    private List<String> billingAddressBeforeShipping;

    private CheckoutAddressPage addresses() {
        return new CheckoutAddressPage(ProductHooks.driver);
    }

    @Then("the billing address step is shown")
    public void billingStepIsShown() {
        Assert.assertTrue("The billing address step should be visible.", addresses().isBillingStepVisible());
    }

    @When("the shopper enters valid billing address details and continues:")
    public void enterAddressAndContinue(DataTable table) {
        Map<String, String> address = new HashMap<>();
        for (Map<String, String> row : table.asMaps(String.class, String.class)) {
            address.put(row.get("field"), row.get("value"));
        }
        addresses().enterBillingAddress(address);
        billingAddressBeforeShipping = addresses().billingAddressValues();
        addresses().continueToShipping();
    }

    @Then("the shipping address step is shown")
    public void shippingStepIsShown() {
        Assert.assertTrue("The shipping address step should be visible.", addresses().isShippingStepVisible());
    }

    @When("the shopper returns to the billing address step")
    public void returnToBillingStep() {
        addresses().returnToBilling();
    }

    @Then("the billing address details are unchanged and editable")
    public void billingAddressIsUnchangedAndEditable() {
        Assert.assertEquals("The billing address details should stay the same.",
                billingAddressBeforeShipping, addresses().billingAddressValues());
        Assert.assertTrue("The billing address should still be editable.", addresses().billingAddressIsEditable());
    }
}
