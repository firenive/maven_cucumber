package hooks;

import io.cucumber.java.Before;
import support.AtmInterfaceFactory;

public class TaggedHooks {

    @Before(value = "@bypass_teller_ui", order = 2)
    public void bypassTellerUI() {
        AtmInterfaceFactory.bypassTellerUI();
    }
}
