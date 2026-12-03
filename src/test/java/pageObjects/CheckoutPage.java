package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutPage {
    private static final String BASE_URL = "https://demowebshop.tricentis.com";
    private static final By ADD_TO_CART = By.cssSelector(".product-item input[value='Add to cart']");
    private static final By CART_LINK = By.cssSelector(".header-links a.ico-cart");
    private static final By TERMS = By.id("termsofservice");
    private static final By CHECKOUT = By.id("checkout");

    private final WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addFirstBookToCart() {
        driver.get(BASE_URL + "/books");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(ADD_TO_CART));
        driver.findElements(ADD_TO_CART).get(0).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".bar-notification"), "The product has been added"));
    }

    public void addCurrentProductToCart() {
        By addButton = By.cssSelector("input[id^='add-to-cart-button-'], button[id^='add-to-cart-button-']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector(".bar-notification"), "The product has been added"));
    }

    public void openCart() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.id("bar-notification")));
        driver.findElement(CART_LINK).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/cart"));
    }

    public void acceptTerms() {
        WebElement terms = driver.findElement(TERMS);
        if (!terms.isSelected()) {
            terms.click();
        }
    }

    public void leaveTermsUnchecked() {
        WebElement terms = driver.findElement(TERMS);
        if (terms.isSelected()) {
            terms.click();
        }
    }

    public void clickCheckout() {
        driver.findElement(CHECKOUT).click();
    }

    public boolean termsWarningIsVisible() {
        By warning = By.xpath("//*[contains(normalize-space(.), 'Please accept the terms of service before the next step.')]");
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(warning)).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException exception) {
            return false;
        }
    }

    public boolean guestOptionIsVisible() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver ->
                !webDriver.findElements(By.id("checkoutasguest")).isEmpty()
                        || !webDriver.findElements(By.cssSelector(".returning-wrapper, .login-block")).isEmpty());
        return driver.findElements(By.id("checkoutasguest")).stream().anyMatch(WebElement::isDisplayed)
                || visibleTextContains("Checkout as a guest");
    }

    public boolean registrationOptionIsVisible() {
        return driver.findElements(By.id("register-button")).stream().anyMatch(WebElement::isDisplayed)
                || visibleTextContains("Register");
    }

    public boolean loginOptionIsVisible() {
        return driver.findElements(By.cssSelector(".returning-wrapper, .login-block")).stream()
                .anyMatch(WebElement::isDisplayed)
                || visibleTextContains("Returning Customer");
    }

    private boolean visibleTextContains(String text) {
        List<WebElement> elements = driver.findElements(By.xpath("//*[contains(normalize-space(.), '" + text + "')]"));
        return elements.stream().anyMatch(WebElement::isDisplayed);
    }
}
