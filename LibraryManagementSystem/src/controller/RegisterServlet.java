package controller;

import dao.UserDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role"); // "student" or "admin"
        
        User user = new User(0, name, email, password, role);
        UserDAO dao = new UserDAO();
        
        if (dao.registerUser(user)) {
            response.sendRedirect("jsp/login.jsp?msg=registered");
        } else {
            response.sendRedirect("jsp/register.jsp?msg=error");
        }
    }
}
