package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShoppingCartPage {
    private static final By QUANTITY = By.cssSelector("input.qty-input");
    private static final By UPDATE_CART = By.cssSelector("input[name='updatecart'], button[name='updatecart']");
    private static final By VALIDATION_MESSAGES = By.cssSelector(
            ".message-error, .validation-summary-errors, #bar-notification");
    private static final By CHECKOUT = By.id("checkout");

    private final WebDriver driver;

    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setFirstProductQuantity(int quantity) {
        WebElement quantityField = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(QUANTITY));
        quantityField.clear();
        quantityField.sendKeys(String.valueOf(quantity));
    }

    public String firstProductQuantity() {
        return driver.findElement(QUANTITY).getAttribute("value");
    }

    public void updateCart() {
        driver.findElement(UPDATE_CART).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(QUANTITY));
    }

    public boolean quantityWarningIsVisible() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(5)).until(webDriver ->
                    webDriver.findElements(VALIDATION_MESSAGES).stream()
                            .filter(WebElement::isDisplayed)
                            .map(WebElement::getText)
                            .anyMatch(ShoppingCartPage::isQuantityWarning));
        } catch (org.openqa.selenium.TimeoutException exception) {
            return false;
        }
    }

    public void clickCheckout() {
        driver.findElement(CHECKOUT).click();
    }

    public boolean checkoutIsBlocked() {
        return driver.getCurrentUrl().contains("/cart");
    }

    private static boolean isQuantityWarning(String text) {
        String message = text.toLowerCase();
        return message.contains("quantity") || message.contains("maximum")
                || message.contains("limit") || message.contains("stock")
                || message.contains("available");
    }
}
