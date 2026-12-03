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
    private static final String DRIVER_PATH = System.getProperty("user.dir") + "\\lib\\chromedriver.exe";

    @Before
    public void openBrowser() {
        System.setProperty("webdriver.chrome.driver", DRIVER_PATH);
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
