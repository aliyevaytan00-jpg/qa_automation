package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private static final String BASE_URL = "https://demowebshop.tricentis.com";
    private static final By EMAIL = By.id("Email");
    private static final By PASSWORD = By.id("Password");
    private static final By LOGIN_BUTTON = By.cssSelector("input.login-button");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void loginWithTestAccount() {
        String email = TestCredentials.email();
        String password = TestCredentials.password();
        String missing = TestCredentials.missingVariables();
        if (!missing.isEmpty()) {
            throw new IllegalStateException("Java cannot read these test account settings: " + missing
                    + ". Add them to the active CucumberRunner configuration as environment variables.");
        }

        driver.get(BASE_URL + "/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL)).sendKeys(email);
        driver.findElement(PASSWORD).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a.ico-logout")));
    }
}
