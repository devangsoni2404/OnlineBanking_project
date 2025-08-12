package com.bank.servlet;
import com.bank.dao.*;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import javax.servlet.ServletException;

public class TransferServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer senderId = (Integer) req.getSession().getAttribute("userId");
        if (senderId==null){ resp.sendRedirect("index.jsp"); return; }
        String recipient = req.getParameter("recipient");
        double amount = Double.parseDouble(req.getParameter("amount"));

        UserDAO udao = new UserDAO();
        double senderBalance = udao.getBalance(senderId);

        try (var conn = com.bank.dao.DBConnection.getConnection()) {
            var ps = conn.prepareStatement("SELECT id FROM users WHERE username=?");
            ps.setString(1, recipient);
            var rs = ps.executeQuery();
            if (rs.next()) {
                int recipientId = rs.getInt("id");
                if (senderBalance >= amount) {
                    udao.updateBalance(senderId, -amount);
                    udao.updateBalance(recipientId, amount);
                    TransactionDAO tdao = new TransactionDAO();
                    tdao.logTransaction(senderId, "TRANSFER to " + recipient, amount);
                    tdao.logTransaction(recipientId, "TRANSFER from " + senderId, amount);
                    resp.sendRedirect("dashboard.jsp");
                } else {
                    resp.getWriter().println("<h3>Insufficient balance</h3>");
                }
            } else {
                resp.getWriter().println("<h3>Recipient not found</h3>");
            }
        } catch (Exception e) { e.printStackTrace(); resp.getWriter().println("<h3>Error</h3>"); }
    }
}
