package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.User;
import service.TransactionService;

public class SendMoneyServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TransactionService transactionService = new TransactionService();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User sender = (User) session.getAttribute("user");

        int receiverId = Integer.parseInt(req.getParameter("receiverId"));
        double amount = Double.parseDouble(req.getParameter("amount"));

        boolean success = transactionService.transferMoney(
                sender.getId(), receiverId, amount
        );

        if (success) {
            resp.sendRedirect(req.getContextPath() + "/success.jsp");
        } else {
            resp.sendRedirect(req.getContextPath() + "/sendMoney.jsp?error=true");
        }
    }
}
