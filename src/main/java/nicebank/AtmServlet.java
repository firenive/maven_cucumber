package nicebank;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class AtmServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().println("""
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="UTF-8">
                <title>ATM</title>
            </head>
            <body>
                <form id="withdrawalForm"
                      action="/withdraw"
                      method="post">
                    <label for="amount">Amount</label>
                    <input type="text" id="amount" name="amount">
                    <ol class="notifications"></ol>
                    <button type="submit" id="withdraw">Withdraw</button>
                </form>

                <script src="/js/jquery-3.7.1.min.js"></script>
                <script src="/js/notifications.js"></script>
            </body>
            </html>
            """
        );
    }
}
