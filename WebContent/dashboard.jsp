<%@ page import="com.bank.dao.UserDAO,java.util.*" %>
<% 
  Integer userId = (Integer) session.getAttribute("userId"); 
  if (userId == null) { response.sendRedirect("index.jsp"); return; }
  UserDAO udao = new UserDAO();
  double balance = udao.getBalance(userId);
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Dashboard</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <h2>Welcome, User <%= userId %></h2>
  <p>Balance: <strong>₹ <%= String.format("%.2f", balance) %></strong></p>
  <ul class="menu">
    <li><a href="deposit.jsp">Deposit</a></li>
    <li><a href="withdraw.jsp">Withdraw</a></li>
    <li><a href="transfer.jsp">Transfer</a></li>
    <li><a href="transactions.jsp">Transactions</a></li>
    <li><a href="LogoutServlet">Logout</a></li>
  </ul>
</div>
</body>
</html>
