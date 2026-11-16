package support;

import hooks.ServerHooks;
import nicebank.Account;
import nicebank.Teller;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.Duration;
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
        By locator = By.xpath("//*[contains(text(),'" + message + "')]");
        WebDriverWait wait = new WebDriverWait(webDriver,
                Duration.ofSeconds(2),Duration.ofMillis(30));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        List<WebElement> list =
                webDriver.findElements(locator);
        return (!list.isEmpty());
    }

    public void type (BigDecimal amount) {
        webDriver.get("http://localhost:" + ServerHooks.PORT);
        WebElement input = webDriver.findElement(By.id("amount"));
        String amountString = amount.toPlainString();
        input.sendKeys(amountString);
        ask("Ready to continue");
    }

    public void ask(String question) {
        JOptionPane.showMessageDialog(
                null,
                question,
                "Ask for response", JOptionPane.PLAIN_MESSAGE
        );
    }

}
