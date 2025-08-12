package com.bank.servlet;
import com.bank.dao.UserDAO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDAO dao = new UserDAO();
        int userId = dao.login(username, password);
        if (userId != -1) {
            HttpSession session = req.getSession();
            session.setAttribute("userId", userId);
            resp.sendRedirect("dashboard.jsp");
        } else {
            resp.getWriter().println("<h3>Invalid credentials</h3>");
        }
    }
}
