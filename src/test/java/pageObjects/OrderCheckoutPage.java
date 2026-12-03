package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderCheckoutPage {
    private static final By SHIPPING_ADDRESS_STEP = By.id("checkout-step-shipping");
    private static final By SHIPPING_ADDRESS_SELECT = By.id("shipping-address-select");
    private static final By SHIPPING_METHOD_STEP = By.id("checkout-step-shipping-method");
    private static final By PAYMENT_METHOD_STEP = By.id("checkout-step-payment-method");
    private static final By PAYMENT_INFO_STEP = By.id("checkout-step-payment-info");
    private static final By CONFIRM_STEP = By.id("checkout-step-confirm-order");
    private static final By SHIPPING_RADIOS = By.cssSelector("input[name='shippingoption']");
    private static final By PAYMENT_RADIOS = By.cssSelector("input[name='paymentmethod']");

    private final WebDriver driver;

    public OrderCheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void continueFromShippingAddress() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(SHIPPING_ADDRESS_STEP));
        List<WebElement> addressSelects = driver.findElements(SHIPPING_ADDRESS_SELECT);
        if (!addressSelects.isEmpty()) {
            Select addresses = new Select(addressSelects.get(0));
            for (int i = 0; i < addresses.getOptions().size(); i++) {
                if (!addresses.getOptions().get(i).getText().trim().equalsIgnoreCase("New Address")) {
                    addresses.selectByIndex(i);
                    break;
                }
            }
        }
        clickVisible(By.cssSelector(
                "#shipping-buttons-container .select-address-next-step-button, " +
                        "#shipping-buttons-container .new-address-next-step-button"));
        waitForEither(SHIPPING_METHOD_STEP, "checkout-step-shipping-method");
    }

    public void selectShippingAndPaymentMethods() {
        selectFirstIfNeeded(SHIPPING_RADIOS);
        clickVisible(By.cssSelector("#shipping-method-buttons-container .shipping-method-next-step-button"));
        waitForEither(PAYMENT_METHOD_STEP, "checkout-step-payment-method");

        selectFirstIfNeeded(PAYMENT_RADIOS);
        clickVisible(By.cssSelector("#payment-method-buttons-container .payment-method-next-step-button"));
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver ->
                isDisplayed(PAYMENT_INFO_STEP) || isDisplayed(CONFIRM_STEP));
    }

    public void continuePaymentInfoAndConfirm() {
        if (isDisplayed(PAYMENT_INFO_STEP)) {
            List<WebElement> paymentInfoButtons = driver.findElements(
                    By.cssSelector("#payment-info-buttons-container .payment-info-next-step-button"));
            if (!paymentInfoButtons.isEmpty() && paymentInfoButtons.get(0).isDisplayed()) {
                paymentInfoButtons.get(0).click();
            }
        }
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(CONFIRM_STEP));
        clickVisible(By.cssSelector("#confirm-order-buttons-container .confirm-order-next-step-button"));
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(webDriver ->
                webDriver.getCurrentUrl().contains("/checkout/completed")
                        || webDriver.findElements(By.cssSelector(".order-completed .title")).stream()
                        .anyMatch(WebElement::isDisplayed));
    }

    public boolean orderConfirmationIsVisible() {
        return driver.findElements(By.cssSelector(".order-completed .title, .order-completed .details"))
                .stream().filter(WebElement::isDisplayed).map(WebElement::getText)
                .anyMatch(text -> text.toLowerCase().contains("successfully processed")
                        || text.toLowerCase().contains("order number"));
    }

    private void selectFirstIfNeeded(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        List<WebElement> radios = driver.findElements(locator);
        for (WebElement radio : radios) {
            if (radio.isDisplayed() && radio.isEnabled() && !radio.isSelected()) {
                radio.click();
                return;
            }
            if (radio.isSelected()) {
                return;
            }
        }
    }

    private void clickVisible(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void waitForEither(By locator, String stepId) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private boolean isDisplayed(By locator) {
        return driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed);
    }
}
