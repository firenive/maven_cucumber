package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import support.AtmInterface;
import support.TestAccount;
import org.springframework.beans.factory.ObjectProvider;

import java.math.BigDecimal;

public class TellerSteps {
    private final ObjectProvider<AtmInterface> tellerProvider;
    private final TestAccount account;

    public TellerSteps(ObjectProvider<AtmInterface> tellerProvider, TestAccount account) {
       this.tellerProvider = tellerProvider;
       this.account = account;
    }

    private AtmInterface teller() {
        return tellerProvider.getObject();
    }

    @When("I request some of my money")
    public void iRequestSomeOfMyMoney() {
        iWithdraw$(new BigDecimal("20.00"));
    }

    @Then("I should see an ask-for-less-money message")
    public void iShouldSeeAnAskForLessMoneyMessage() {
        Assertions.assertTrue(
                teller().isDisplaying("Insufficient ATM funds"),
                "Expected insufficient ATM funds message not displayed"
        );
    }

    @When("I type ${bigdecimal}")
    public void iType$(BigDecimal amount) {
        teller().type(amount);
    }

    @When("I withdraw ${bigdecimal}")
    public void iWithdraw$(BigDecimal amount) {
        teller().withdrawFrom(account.getAccount(), amount);
    }

    @Then("I should see an out-of-order message")
    public void iShouldSeeAnOutOfOrderMessage() {
        Assertions.assertTrue(teller().isDisplaying("Out of order"), "Expected error message not displayed");
    }

}
