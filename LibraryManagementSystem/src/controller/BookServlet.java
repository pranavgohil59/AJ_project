package controller;

import dao.BookDAO;
import model.Book;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        Book book = new Book(0, title, author, quantity);
        BookDAO dao = new BookDAO();
        
        if (dao.addBook(book)) {
            response.sendRedirect("jsp/adminDashboard.jsp?msg=book_added");
        } else {
            response.sendRedirect("jsp/addBook.jsp?msg=error");
        }
    }
}
