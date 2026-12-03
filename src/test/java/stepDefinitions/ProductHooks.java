package stepDefinitions;

import io.cucumber.java.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProductHooks {
    public static WebDriver driver;

    @Before
    public void openBrowser() {
        // Let Selenium Manager select a ChromeDriver compatible with the installed Chrome.
        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
    }

    @After
    public void closeBrowser(Scenario scenario) {
        if (driver == null) {
            return;
        }
        try {
            if (scenario.isFailed()) {
                System.out.println("Current Page URL is " + driver.getCurrentUrl());
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "failure screenshot");
            }
        } catch (WebDriverException unsupportedScreenshot) {
            System.err.println(unsupportedScreenshot.getMessage());
        } finally {
            driver.quit();
            driver = null;
        }
    }
}
