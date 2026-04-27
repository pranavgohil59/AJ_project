<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - LMS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Login to Library</h2>
    <form action="../LoginServlet" method="post">
        <label>Email:</label>
        <input type="email" name="email" required>
        <label>Password:</label>
        <input type="password" name="password" required>
        <button type="submit" class="btn">Login</button>
    </form>
    <p style="text-align:center;">Don't have an account? <a href="register.jsp">Register</a></p>
    <div style="text-align:center; margin-top:20px;">
        <a href="../index.jsp" style="color:#7f8c8d; text-decoration:none;">&larr; Back to Home</a>
    </div>
</div>
</body>
</html>
