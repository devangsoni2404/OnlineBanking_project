<%@ page session="false" %>
<% Integer userId = (Integer) session.getAttribute("userId"); if (userId==null){ response.sendRedirect("index.jsp"); return; } %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Transfer</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <h2>Transfer</h2>
  <form action="TransferServlet" method="post">
    <input type="text" name="recipient" placeholder="Recipient username" required><br>
    <input type="number" step="0.01" name="amount" placeholder="Amount" required><br>
    <button type="submit">Transfer</button>
  </form>
  <p><a href="dashboard.jsp">Back to Dashboard</a></p>
</div>
</body>
</html>
