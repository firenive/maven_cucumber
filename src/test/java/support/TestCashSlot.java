package support;

import nicebank.CashSlot;

import java.math.BigDecimal;

public class TestCashSlot extends CashSlot {
    private boolean faulty;

    public TestCashSlot() {
        super.load(new BigDecimal("1000.00"));
    }

    public void injectFault() {
        faulty = true;
    }

    public void dispense(BigDecimal dollars) {
        if (faulty) {
            throw new RuntimeException("Out of order");
        } else {
            super.dispense(dollars);
        }
    }
}
