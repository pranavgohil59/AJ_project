package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.Issue;
import util.DBConnection;
import java.util.List;
import java.util.ArrayList;
import model.IssuedBook;

public class IssueDAO {
    
    public boolean issueBook(Issue issue) {
        boolean success = false;
        String insertQuery = "INSERT INTO issued_books (user_id, book_id, issue_date, return_date) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(insertQuery)) {
            
            pst.setInt(1, issue.getUserId());
            pst.setInt(2, issue.getBookId());
            pst.setDate(3, issue.getIssueDate());
            pst.setDate(4, issue.getReturnDate());
            
            int rows = pst.executeUpdate();
            if (rows > 0) {
                // Decrease book quantity
                new BookDAO().updateBookQuantity(issue.getBookId(), -1);
                success = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return success;
    }
    
    public boolean returnBook(int issueId, int bookId) {
        boolean success = false;
        String deleteQuery = "DELETE FROM issued_books WHERE issue_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(deleteQuery)) {
            
            pst.setInt(1, issueId);
            int rows = pst.executeUpdate();
            if (rows > 0) {
                // Increase book quantity
                new BookDAO().updateBookQuantity(bookId, 1);
                success = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return success;
    }
    public List<IssuedBook> getIssuedBooksByUserId(int userId) {
        List<IssuedBook> list = new ArrayList<>();
        String query = "SELECT i.issue_id, b.book_id, b.title, b.author, i.issue_date, i.return_date " +
                       "FROM issued_books i JOIN books b ON i.book_id = b.book_id " +
                       "WHERE i.user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, userId);
            try (java.sql.ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    list.add(new IssuedBook(
                        rs.getInt("issue_id"),
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDate("issue_date"),
                        rs.getDate("return_date")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
