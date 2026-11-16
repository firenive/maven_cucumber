package nicebank;

import org.eclipse.jetty.ee10.servlet.ServletContextHandler;
import org.eclipse.jetty.ee10.servlet.ServletHolder;
import org.eclipse.jetty.server.Server;
import org.javalite.activejdbc.Base;
import java.nio.file.Path;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.handler.ResourceHandler;
import org.eclipse.jetty.util.resource.ResourceFactory;
import org.eclipse.jetty.server.handler.ContextHandler;

public class AtmServer {
    private final Server server;

    public AtmServer(int port, CashSlot cashSlot, Account account) {
        server = new Server(port);
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");

        ResourceHandler resources = new ResourceHandler();

        resources.setBaseResource(
                ResourceFactory.of(resources).newResource(
                        Path.of("src/main/webapp/js").toAbsolutePath()
                )
        );
        resources.setDirAllowed(false);

        ContextHandler staticFiles = new ContextHandler("/js");
        staticFiles.setHandler(resources);

        server.setHandler(new Handler.Sequence(staticFiles, context));

        context.addServlet(new ServletHolder(new WithdrawalServlet(cashSlot, account)), "/withdraw");
        context.addServlet(new ServletHolder(new AtmServlet()), "/");
        context.addServlet(new ServletHolder(new ValidationServlet(cashSlot)), "/validate");
    }
    public void start() throws Exception {
        server.start();
        System.out.println("Listening on " + server.getURI());
    }
    public void stop() throws Exception {
        server.stop();
        System.out.println("Server shutdown");
    }

    public static void main(String[] args) throws Exception {
        Base.open("com.mysql.cj.jdbc.Driver",
                "jdbc:mysql://localhost:3306/bank",
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD"));
         new AtmServer(9988, new CashSlot(), new Account()).start();
    }
    // mvn compile exec:java -Dexec.mainClass=nicebank.AtmServer


}
