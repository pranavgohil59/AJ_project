<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null || !"student".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../css/style.css">
</head>
<body>
<div class="container" style="text-align:center;">
    <h2>Welcome Student: <%= user.getName() %></h2>
    <p>Welcome to the Library Management Dashboard. Explore our awesome collection.</p>
    <br>
    <div style="display: flex; gap: 15px; justify-content: center; margin-bottom: 30px;">
        <a href="viewBooks.jsp" class="btn">Search & View Books</a>
        <a href="../LogoutServlet" class="btn" style="background:#e74c3c;">Logout</a>
    </div>

    <h3>Your Issued Books</h3>
    <%
        String msg = request.getParameter("msg");
        if ("returned".equals(msg)) { out.print("<p style='color:green;'>Book returned successfully!</p>"); }
        if ("issued".equals(msg)) { out.print("<p style='color:green;'>Book issued successfully!</p>"); }
        
        java.util.List<model.IssuedBook> myBooks = new dao.IssueDAO().getIssuedBooksByUserId(user.getId());
        if (myBooks != null && !myBooks.isEmpty()) {
    %>
    <table>
        <tr>
            <th>Title</th>
            <th>Author</th>
            <th>Issue Date</th>
            <th>Return Due</th>
            <th>Action</th>
        </tr>
        <% for(model.IssuedBook ib : myBooks) { %>
        <tr>
            <td><%= ib.getTitle() %></td>
            <td><%= ib.getAuthor() %></td>
            <td><%= ib.getIssueDate() %></td>
            <td><strong style="color:#d35400;"><%= ib.getReturnDate() %></strong></td>
            <td>
                <form action="../ReturnServlet" method="post" style="margin:0;">
                    <input type="hidden" name="issueId" value="<%= ib.getIssueId() %>">
                    <input type="hidden" name="bookId" value="<%= ib.getBookId() %>">
                    <button type="submit" class="btn" style="padding: 5px 10px; background: #e67e22; border-radius: 4px;">Return</button>
                </form>
            </td>
        </tr>
        <% } %>
    </table>
    <% } else { %>
        <p style="color:#666;">You have no books currently issued.</p>
    <% } %>
</div>
</body>
</html>
