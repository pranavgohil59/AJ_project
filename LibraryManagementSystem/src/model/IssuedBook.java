package model;

import java.sql.Date;

public class IssuedBook {
    private int issueId;
    private int bookId;
    private String title;
    private String author;
    private Date issueDate;
    private Date returnDate;

    public IssuedBook(int issueId, int bookId, String title, String author, Date issueDate, Date returnDate) {
        this.issueId = issueId;
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public int getIssueId() { return issueId; }
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Date getIssueDate() { return issueDate; }
    public Date getReturnDate() { return returnDate; }
}
