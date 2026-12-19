package hooks;

import fruit.FruitServer;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class FruitServerHooks {
    public static final int PORT = 8888;
    private FruitServer server;

    @Before(value = "@fruit_api", order = 10)
    public void startServer() throws Exception {
        server = new FruitServer(PORT);
        server.start();
    }

    @After("@fruit_api")
    public void stopServer() throws Exception {
        if (server != null) {
            server.stop();
        }
    }
}
