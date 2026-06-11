package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import dao.TransactionDAO;
import model.Transaction;
import model.User;

public class TransactionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private TransactionDAO transactionDAO = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        List<Transaction> transactions =
                transactionDAO.getTransactionsByUser(user.getId());

        if (transactions == null) {
            transactions = List.of(); // prevent JSP crash
        }

        req.setAttribute("transactions", transactions);
        req.getRequestDispatcher("/transactions.jsp").forward(req, resp);
    }
}
