package steps.part2;

import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import support.TestCashSlot;

import java.math.BigDecimal;

public class CashSlotSteps {
    private final TestCashSlot cashSlot;

    public CashSlotSteps(TestCashSlot cashSlot) {
        this.cashSlot = cashSlot;
    }

    @Then("${bigdecimal} should be dispensed")
    public void $ShouldBeDispensed(BigDecimal amount) {
        BigDecimal actual = cashSlot.getContents();
        Assertions.assertTrue(amount.compareTo(actual) == 0,
                "Incorrect amount dispensed: expected " + amount + ", but was " + actual);
    }

    @Given("the ATM contains ${bigdecimal}")
    public void theATMContains$(BigDecimal amount) {
        cashSlot.load(amount);
    }

    @But("the cash slot has develop a fault")
    public void theCashSlotHasDevelopAFault() throws Throwable {
        cashSlot.injectFault();
    }
}
