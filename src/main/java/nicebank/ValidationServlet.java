package nicebank;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;

public class ValidationServlet extends HttpServlet {

    private CashSlot cashSlot;

    public ValidationServlet(CashSlot cashSlot) {
        this.cashSlot = cashSlot;
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_OK);

        BigDecimal amount = new BigDecimal(request.getParameter("amount"));

        if (cashSlot.canDispense(amount)) {
            response.getWriter().println("{\"content\":\"\"}");
        } else {
            response.getWriter().println("" +
                    "{\"content\":\"Insufficient ATM funds\"}");
        }
    }
}
