package com.bank.servlet;
import com.bank.dao.*;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import javax.servlet.ServletException;

public class DepositServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer userId = (Integer) req.getSession().getAttribute("userId");
        if (userId==null){ resp.sendRedirect("index.jsp"); return; }
        double amount = Double.parseDouble(req.getParameter("amount"));

        UserDAO udao = new UserDAO();
        TransactionDAO tdao = new TransactionDAO();

        if (udao.updateBalance(userId, amount)) {
            tdao.logTransaction(userId, "DEPOSIT", amount);
            resp.sendRedirect("dashboard.jsp");
        } else {
            resp.getWriter().println("<h3>Deposit failed</h3>");
        }
    }
}
