package steps.part2;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nicebank.Teller;
import org.junit.jupiter.api.Assertions;
import support.AtmUserInterface;
import support.TestAccount;

import java.math.BigDecimal;

public class TellerSteps {
    private final AtmUserInterface teller;
    TestAccount account;

    public TellerSteps(AtmUserInterface teller, TestAccount account) {
       this.teller = teller;
       this.account = account;
    }

    @When("I request some of my money")
    public void iRequestSomeOfMyMoney() {
        iWithdraw$(new BigDecimal("20.00"));
    }

    @Then("I should see an ask-for-less-money message")
    public void iShouldSeeAnAskForLessMoneyMessage() {
        Assertions.assertTrue(
                teller.isDisplaying("Insufficient ATM funds"),
                "Expected insufficient ATM funds message not displayed"
        );
    }

    @When("I type ${bigdecimal}")
    public void iType$(BigDecimal amount) {
        teller.type(amount);
    }

    @When("I withdraw ${bigdecimal}")
    public void iWithdraw$(BigDecimal amount) {
        teller.withdrawFrom(account.getAccount(), amount);
    }

    @Then("I should see an out-of-order message")
    public void iShouldSeeAnOutOfOrderMessage() {
        Assertions.assertTrue(teller.isDisplaying("Out of order"), "Expected error message not displayed");
    }

}
