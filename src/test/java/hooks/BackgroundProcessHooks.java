package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import nicebank.TransactionProcessor;

public class BackgroundProcessHooks {
    private Thread transactionProcessorThread;

    @Before("@withdrawal")
    public void startBackgroundThread(){
        transactionProcessorThread = new Thread() {
            public void run() {
                TransactionProcessor processor = new TransactionProcessor();
                processor.process();
            }
        };
        transactionProcessorThread.start();
    }
    @After("@withdrawal")
    public void stopBackgroundThread() {
        transactionProcessorThread.interrupt();
    }
}
