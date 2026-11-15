package support;

import hooks.ServerHooks;
import nicebank.Account;
import nicebank.Teller;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

public class AtmUserInterface implements Teller {
    private final WebDriver webDriver;
    public AtmUserInterface(MyWebDriver myWebDriver) {
        this.webDriver = myWebDriver.getDriver();
    }


    @Override
    public void withdrawFrom(Account account, BigDecimal dollars) {
        webDriver.get("http://localhost:" + ServerHooks.PORT);
        webDriver.findElement(By.id("amount")).sendKeys(dollars.toPlainString());
        webDriver.findElement(By.id("withdraw")).click();
    }
    public boolean isDisplaying(String message) {
        List<WebElement> list =
                webDriver.findElements(By.xpath("//*[contains(text(),'" + message + "')]"));
        return (!list.isEmpty());
    }

}
