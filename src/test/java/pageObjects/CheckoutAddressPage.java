package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CheckoutAddressPage {
    private static final By BILLING_STEP = By.id("checkout-step-billing");
    private static final By SHIPPING_STEP = By.id("checkout-step-shipping");
    private static final By BILLING_ADDRESS_SELECT = By.id("billing-address-select");
    private static final By FIRST_NAME = By.id("BillingNewAddress_FirstName");
    private static final By LAST_NAME = By.id("BillingNewAddress_LastName");
    private static final By EMAIL = By.id("BillingNewAddress_Email");
    private static final By COUNTRY = By.id("BillingNewAddress_CountryId");
    private static final By CITY = By.id("BillingNewAddress_City");
    private static final By ADDRESS = By.id("BillingNewAddress_Address1");
    private static final By POSTAL_CODE = By.id("BillingNewAddress_ZipPostalCode");
    private static final By PHONE = By.id("BillingNewAddress_PhoneNumber");
    private static final By BILLING_CONTINUE = By.cssSelector(
            "#billing-buttons-container .new-address-next-step-button, " +
                    "#billing-buttons-container .select-address-next-step-button");

    private final WebDriver driver;

    public CheckoutAddressPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isBillingStepVisible() {
        return isDisplayed(BILLING_STEP);
    }

    public void enterBillingAddress(Map<String, String> address) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(BILLING_STEP));

        List<WebElement> addressSelects = driver.findElements(BILLING_ADDRESS_SELECT);
        if (!addressSelects.isEmpty()) {
            Select addresses = new Select(addressSelects.get(0));
            if (addresses.getOptions().stream().anyMatch(option -> option.getText().trim().equals("New Address"))) {
                addresses.selectByVisibleText("New Address");
                wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME));
            }
        }

        List<WebElement> countries = driver.findElements(COUNTRY);
        String country = address.get("country");
        if (!countries.isEmpty() && country != null && !country.isBlank()) {
            new Select(countries.get(0)).selectByVisibleText(country);
        }

        setField(FIRST_NAME, address.get("first name"));
        setField(LAST_NAME, address.get("last name"));
        setField(EMAIL, TestCredentials.email());
        setField(CITY, address.get("city"));
        setField(ADDRESS, address.get("address"));
        setField(POSTAL_CODE, address.get("postal code"));
        setField(PHONE, address.get("phone"));
    }

    public List<String> billingAddressValues() {
        List<String> values = new ArrayList<String>();
        for (By locator : List.of(FIRST_NAME, LAST_NAME, EMAIL, CITY, ADDRESS, POSTAL_CODE, PHONE)) {
            List<WebElement> fields = driver.findElements(locator);
            values.add(fields.isEmpty() ? "" : fields.get(0).getAttribute("value"));
        }
        return values;
    }

    public void continueToShipping() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(BILLING_CONTINUE)).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(SHIPPING_STEP));
    }

    public boolean isShippingStepVisible() {
        return isDisplayed(SHIPPING_STEP);
    }

    public void returnToBilling() {
        List<WebElement> backButtons = driver.findElements(By.xpath(
                "//button[normalize-space()='Back'] | //input[@value='Back'] | //a[normalize-space()='Back']"));
        if (!backButtons.isEmpty() && backButtons.get(0).isDisplayed()) {
            backButtons.get(0).click();
        } else {
            driver.findElement(By.cssSelector("#opc-billing .step-title")).click();
        }
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(BILLING_STEP));
    }

    public boolean billingAddressIsEditable() {
        boolean anyFieldEditable = List.of(FIRST_NAME, LAST_NAME, EMAIL, CITY, ADDRESS, POSTAL_CODE, PHONE)
                .stream()
                .flatMap(locator -> driver.findElements(locator).stream())
                .anyMatch(field -> field.isDisplayed() && field.isEnabled());
        if (anyFieldEditable) {
            return true;
        }
        return driver.findElements(By.cssSelector("#checkout-step-billing a, #checkout-step-billing button"))
                .stream().anyMatch(element -> element.isDisplayed()
                        && element.getText().trim().equalsIgnoreCase("Edit"));
    }

    private void setField(By locator, String value) {
        if (value == null || value.isBlank()) {
            return;
        }
        WebElement field = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        field.clear();
        field.sendKeys(value);
    }

    private boolean isDisplayed(By locator) {
        return driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed);
    }
}
