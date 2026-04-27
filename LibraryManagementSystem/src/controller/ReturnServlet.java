package controller;

import dao.IssueDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/ReturnServlet")
public class ReturnServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || !"student".equals(user.getRole())) {
            response.sendRedirect("jsp/login.jsp");
            return;
        }
        
        int issueId = Integer.parseInt(request.getParameter("issueId"));
        int bookId = Integer.parseInt(request.getParameter("bookId"));
        
        IssueDAO dao = new IssueDAO();
        if (dao.returnBook(issueId, bookId)) {
            response.sendRedirect("jsp/userDashboard.jsp?msg=returned");
        } else {
            response.sendRedirect("jsp/userDashboard.jsp?msg=error");
        }
    }
}
