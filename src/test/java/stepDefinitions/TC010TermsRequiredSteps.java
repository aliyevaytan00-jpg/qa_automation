package stepDefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TC010TermsRequiredSteps {
    @Then("the site asks the shopper to accept the terms")
    public void siteAsksForTermsAcceptance() {
        try {
            Alert alert = new WebDriverWait(ProductHooks.driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.alertIsPresent());
            String message = alert.getText();
            alert.accept();
            Assert.assertTrue("The alert should ask the shopper to accept the terms.",
                    message.toLowerCase().contains("accept") && message.toLowerCase().contains("terms"));
        } catch (NoAlertPresentException | TimeoutException exception) {
            Assert.fail("The site should ask the shopper to accept the terms.");
        }
    }
}
