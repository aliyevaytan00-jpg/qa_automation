package stepDefinitions;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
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
                scenario.write("Current Page URL is " + driver.getCurrentUrl());
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.embed(screenshot, "image/png");
            }
        } catch (WebDriverException unsupportedScreenshot) {
            System.err.println(unsupportedScreenshot.getMessage());
        } finally {
            driver.quit();
            driver = null;
        }
    }
}
