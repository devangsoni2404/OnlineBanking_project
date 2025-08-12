<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Register - Online Banking</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <h2>Register</h2>
  <form action="RegisterServlet" method="post">
    <input type="text" name="username" placeholder="Username" required><br>
    <input type="password" name="password" placeholder="Password" required><br>
    <button type="submit">Register</button>
  </form>
  <p>Already have an account? <a href="index.jsp">Login</a></p>
</div>
</body>
</html>
