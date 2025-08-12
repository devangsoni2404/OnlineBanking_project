package com.bank.servlet;
import com.bank.dao.*;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import javax.servlet.ServletException;

public class WithdrawServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer userId = (Integer) req.getSession().getAttribute("userId");
        if (userId==null){ resp.sendRedirect("index.jsp"); return; }
        double amount = Double.parseDouble(req.getParameter("amount"));

        UserDAO udao = new UserDAO();
        double balance = udao.getBalance(userId);

        if (balance >= amount && udao.updateBalance(userId, -amount)) {
            TransactionDAO tdao = new TransactionDAO();
            tdao.logTransaction(userId, "WITHDRAW", amount);
            resp.sendRedirect("dashboard.jsp");
        } else {
            resp.getWriter().println("<h3>Insufficient balance</h3>");
        }
    }
}
