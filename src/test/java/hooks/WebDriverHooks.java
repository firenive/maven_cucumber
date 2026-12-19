package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import support.MyWebDriver;

public class WebDriverHooks {
    private final MyWebDriver myWebDriver;
    public WebDriverHooks(MyWebDriver myWebDriver) {
        this.myWebDriver = myWebDriver;
    }
    @After("@withdrawal and not @bypass_teller_ui")
    public void finish(Scenario scenario) {
        WebDriver webDriver = myWebDriver.getDriver();
        try {
            byte[] screenshot = ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot,"image/png", "screenshot");
        } catch (WebDriverException e) {
            System.err.println(e.getMessage());
        }
    }
    @Before(
            value = "@withdrawal and not @bypass_teller_ui",
            order = 20)
    public void clearCookies() {
        WebDriver driver = myWebDriver.getDriver();
        driver.get("http://localhost:" + ServerHooks.PORT);
        driver.manage().deleteAllCookies();
    }
}

