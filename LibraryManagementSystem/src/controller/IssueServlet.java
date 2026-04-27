package controller;

import dao.IssueDAO;
import model.Issue;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/IssueServlet")
public class IssueServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || !"student".equals(user.getRole())) {
            response.sendRedirect("jsp/login.jsp");
            return;
        }
        
        // Setup issue date as today and return date as 1 month later
        java.util.Calendar cal = java.util.Calendar.getInstance();
        Date issueDate = new Date(cal.getTimeInMillis());
        cal.add(java.util.Calendar.MONTH, 1);
        Date returnDate = new Date(cal.getTimeInMillis());
        
        Issue issue = new Issue(0, user.getId(), bookId, issueDate, returnDate);
        IssueDAO dao = new IssueDAO();
        
        if (dao.issueBook(issue)) {
            response.sendRedirect("jsp/userDashboard.jsp?msg=issued");
        } else {
            response.sendRedirect("jsp/viewBooks.jsp?msg=error");
        }
    }
}
