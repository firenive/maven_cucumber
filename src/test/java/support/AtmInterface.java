package support;

import nicebank.Teller;

import java.math.BigDecimal;

public interface AtmInterface extends Teller {
    void type(BigDecimal amount);
    boolean isDisplaying(String message);
}
