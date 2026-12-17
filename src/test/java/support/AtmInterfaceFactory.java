package support;

import nicebank.CashSlot;


public class AtmInterfaceFactory {

    private static boolean bypassTellerUi = false;

    public static void reset() {
        bypassTellerUi = false;
    }

    public static void bypassTellerUI() {
        bypassTellerUi = true;
    }

    public static AtmInterface createAtmInterface(MyWebDriver webDriver, CashSlot cashSlot) {

        if (bypassTellerUi) {
            return new AtmProgrammaticInterface(cashSlot);
        }
        return new AtmUserInterface(webDriver);
    }
}
