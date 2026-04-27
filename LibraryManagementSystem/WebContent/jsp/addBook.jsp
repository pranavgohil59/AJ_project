<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null || !"admin".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Book</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Add a new Book</h2>
    <form action="../BookServlet" method="post">
        <label>Title:</label>
        <input type="text" name="title" required>
        <label>Author:</label>
        <input type="text" name="author" required>
        <label>Quantity:</label>
        <input type="number" name="quantity" min="1" value="1" required>
        <button type="submit" class="btn">Add Book</button>
    </form>
    <br>
    <div style="text-align:center;">
        <a href="adminDashboard.jsp" style="color:#7f8c8d; text-decoration:none;">&larr; Back to Dashboard</a>
    </div>
</div>
</body>
</html>
