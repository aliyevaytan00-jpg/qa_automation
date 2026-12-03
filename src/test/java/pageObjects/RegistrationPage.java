package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    private static final String BASE_URL = "https://demowebshop.tricentis.com";
    private static final By FIRST_NAME = By.id("FirstName");
    private static final By LAST_NAME = By.id("LastName");
    private static final By EMAIL = By.id("Email");
    private static final By PASSWORD = By.id("Password");
    private static final By CONFIRM_PASSWORD = By.id("ConfirmPassword");
    private static final By REGISTER_OPTION = By.cssSelector(
            ".checkout-as-guest-or-register-block .register-button, input.register-button, button.register-button");
    private static final By REGISTER_BUTTON = By.id("register-button");
    private static final By LOGOUT_LINK = By.cssSelector("a.ico-logout");

    private final WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void registerNewLoggedInUser() {
        TestCredentials.createFreshAccount();
        driver.get(BASE_URL + "/register");
        fillAndSubmit();
        waitUntilLoggedIn();
    }

    public void registerFromCheckoutAndReturnToCheckout() {
        TestCredentials.createFreshAccount();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(REGISTER_OPTION)).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME));
        fillAndSubmit();
        waitUntilLoggedIn();

        driver.get(BASE_URL + "/cart");
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.acceptTerms();
        checkout.clickCheckout();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout-step-billing")));
    }

    private void fillAndSubmit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME)).sendKeys("QA");
        driver.findElement(LAST_NAME).sendKeys("Shopper");
        driver.findElement(EMAIL).sendKeys(TestCredentials.email());
        driver.findElement(PASSWORD).sendKeys(TestCredentials.password());
        driver.findElement(CONFIRM_PASSWORD).sendKeys(TestCredentials.password());
        driver.findElement(REGISTER_BUTTON).click();
    }

    private void waitUntilLoggedIn() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(LOGOUT_LINK));
    }
}
