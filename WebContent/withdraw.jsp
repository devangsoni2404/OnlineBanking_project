<%@ page session="false" %>
<% Integer userId = (Integer) session.getAttribute("userId"); if (userId==null){ response.sendRedirect("index.jsp"); return; } %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Withdraw</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <h2>Withdraw</h2>
  <form action="WithdrawServlet" method="post">
    <input type="number" step="0.01" name="amount" placeholder="Amount" required><br>
    <button type="submit">Withdraw</button>
  </form>
  <p><a href="dashboard.jsp">Back to Dashboard</a></p>
</div>
</body>
</html>
