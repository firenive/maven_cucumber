package support;

import nicebank.Account;
import nicebank.AutomatedTeller;
import nicebank.CashSlot;

import java.math.BigDecimal;

public class AtmProgrammaticInterface implements  AtmInterface {

    private  final CashSlot cashSlot;
    private String lastMessage = "";

    public AtmProgrammaticInterface(CashSlot cashSlot) {
        this.cashSlot = cashSlot;
    }

    @Override
    public void withdrawFrom(Account account, BigDecimal amount) {
        lastMessage = "";

        try {
            AutomatedTeller teller = new AutomatedTeller(cashSlot);
            teller.withdrawFrom(account, amount);
        } catch (RuntimeException e) {
            lastMessage = e.getMessage();
        }
    }

    @Override
    public void type(BigDecimal amount) {
        if (cashSlot.canDispense(amount)) {
            lastMessage = "";
        } else {
            lastMessage = "Insufficient ATM funds";
        }
    }

    @Override
    public boolean isDisplaying(String message) {
        return  message.equals(lastMessage);
    }
}
