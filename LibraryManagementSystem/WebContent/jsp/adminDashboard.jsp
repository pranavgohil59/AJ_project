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
    <title>Admin Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container" style="text-align:center;">
    <h2>Welcome Admin: <%= user.getName() %></h2>
    <p>Use the portals below to manage the Library Operations</p>
    <br>
    <div style="display: flex; gap: 15px; justify-content: center;">
        <a href="addBook.jsp" class="btn">Add New Book</a>
        <a href="viewBooks.jsp" class="btn">View All Books</a>
        <a href="../LogoutServlet" class="btn" style="background:#e74c3c;">Logout</a>
    </div>
</div>
</body>
</html>
