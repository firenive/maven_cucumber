package nicebank;

import java.math.BigDecimal;

public class CashSlot {
    private BigDecimal contents;
    private BigDecimal available;


    public BigDecimal getContents() {
        return contents;
    }
    public void load(BigDecimal dollars) {
        available = dollars;
    }

    public CashSlot() {
        this.contents = BigDecimal.ZERO;
        this.available = BigDecimal.ZERO;
    }

    public void dispense(BigDecimal requested) {
        if (available.compareTo(requested) >= 0) {
            contents = requested;
            available = available.subtract(requested);
        } else {
            throw new RuntimeException("Insufficient ATM funds");
        }
    }
    public boolean canDispense(BigDecimal requested) {
        return available.compareTo(requested) >= 0;
    }
}
