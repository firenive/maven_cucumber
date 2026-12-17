package hooks;


import io.cucumber.java.Before;
import support.AtmInterfaceFactory;
import nicebank.TransactionQueue;

public class ResetHooks {
    @Before(order = 1)
    public void reset() {
        AtmInterfaceFactory.reset();
        TransactionQueue.clear();
    }
//    @After
//    public void rollback() {
//        Base.rollbackTransaction();
//    }
}
