<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register - LMS</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Register new user</h2>
    <form action="../RegisterServlet" method="post">
        <label>Name:</label>
        <input type="text" name="name" required>
        <label>Email:</label>
        <input type="email" name="email" required>
        <label>Password:</label>
        <input type="password" name="password" required>
        <label>Role:</label>
        <select name="role">
            <option value="student">Student</option>
            <option value="admin">Admin</option>
        </select>
        <button type="submit" class="btn">Register</button>
    </form>
    <p style="text-align:center;">Already have an account? <a href="login.jsp">Login</a></p>
</div>
</body>
</html>
