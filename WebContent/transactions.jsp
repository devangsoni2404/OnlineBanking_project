<%@ page import="com.bank.dao.TransactionDAO,java.util.*" %>
<% Integer userId = (Integer) session.getAttribute("userId"); if (userId==null){ response.sendRedirect("index.jsp"); return; } %>
<% TransactionDAO tdao = new TransactionDAO(); List<String> tx = tdao.getTransactions(userId); %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Transactions</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <h2>Transactions</h2>
  <table class="tx">
    <tr><th>Date</th><th>Type</th><th>Amount</th></tr>
    <% for(String s: tx){ %>
      <% String[] parts = s.split(" - "); %>
      <tr>
        <td><%= parts.length>0 ? parts[0] : "" %></td>
        <td><%= parts.length>1 ? parts[1] : "" %></td>
        <td><%= parts.length>2 ? parts[2] : "" %></td>
      </tr>
    <% } %>
  </table>
  <p><a href="dashboard.jsp">Back to Dashboard</a></p>
</div>
</body>
</html>
