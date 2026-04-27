<%@ page import="dao.BookDAO" %>
<%@ page import="model.Book" %>
<%@ page import="java.util.List" %>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>View Books</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container">
    <h2>Library Book Collection</h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Author</th>
            <th>Available</th>
            <% if("student".equals(user.getRole())) { %>
            <th>Action</th>
            <% } %>
        </tr>
        <%
            BookDAO bDao = new BookDAO();
            List<Book> list = bDao.getAllBooks();
            for(Book b : list) {
        %>
        <tr>
            <td><%= b.getBookId() %></td>
            <td><%= b.getTitle() %></td>
            <td><%= b.getAuthor() %></td>
            <td><%= b.getQuantity() %></td>
            <% if("student".equals(user.getRole())) { %>
            <td>
                <% if(b.getQuantity() > 0) { %>
                <form action="../IssueServlet" method="post" style="display:inline;">
                    <input type="hidden" name="bookId" value="<%= b.getBookId() %>">
                    <button type="submit" class="btn" style="padding: 5px 10px; background:#2ecc71;">Issue</button>
                </form>
                <% } else { %>
                <span style="color:#e74c3c; font-weight:600;">Out of Stock</span>
                <% } %>
            </td>
            <% } %>
        </tr>
        <% } %>
    </table>
    <br>
    <div style="text-align:center;">
        <a href="<%= "admin".equals(user.getRole()) ? "adminDashboard.jsp" : "userDashboard.jsp" %>" style="color:#7f8c8d; text-decoration:none;">&larr; Back to Dashboard</a>
    </div>
</div>
</body>
</html>
