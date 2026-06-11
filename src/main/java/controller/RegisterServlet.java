package controller;

import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import java.io.IOException;
import service.AuthService;

public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private AuthService authService = new AuthService();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println(">>> RegisterServlet HIT");

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        boolean status = authService.register(name, email, password);

        System.out.println("Register status = " + status);

        if (status) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
        } else {
            resp.sendRedirect(req.getContextPath() + "/register.jsp?error=true");
        }
    }
}
