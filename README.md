# 📚 Library Management System

A web-based **Library Management System** developed using **Java EE** that allows librarians to efficiently manage books, members, book issuing, returns, and library records. The project follows the **Model-View-Controller (MVC)** architecture, making the code modular, maintainable, and scalable.

---

## 🚀 Features

### 📖 Book Management
- Add new books
- Update book details
- Delete books
- View all books
- Search books by title, author, or category

### 👤 Member Management
- Register new members
- Update member information
- Delete members
- View all registered members

### 🔄 Book Issue & Return
- Issue books to members
- Return issued books
- Track issued books
- Prevent issuing unavailable books
- Calculate book availability

### 📊 Dashboard
- Total Books
- Total Members
- Issued Books
- Available Books
- Returned Books

### 🔍 Search Functionality
- Search books instantly
- Search members
- Filter available books

---

# 🛠️ Tech Stack

| Technology | Purpose |
|------------|----------|
| Java | Backend Development |
| JSP | Dynamic Web Pages |
| JSTL | JSP Tag Library |
| Servlets | Controller Layer |
| MVC Architecture | Project Structure |
| Apache Tomcat | Application Server |
| MySQL | Database |
| JDBC | Database Connectivity |
| HTML5 | Structure |
| CSS3 | Styling |
| Bootstrap | Responsive UI |
| JavaScript | Client-side Functionality |

---

# 🏗️ MVC Architecture

```
LibraryManagementSystem
│
├── src
│   ├── controller
│   │      BookController.java
│   │      MemberController.java
│   │      IssueController.java
│   │
│   ├── model
│   │      Book.java
│   │      Member.java
│   │      IssueBook.java
│   │
│   ├── dao
│   │      BookDAO.java
│   │      MemberDAO.java
│   │      IssueDAO.java
│   │
│   ├── util
│   │      DBConnection.java
│   │
│   └── filter
│          AuthenticationFilter.java
│
├── WebContent
│   ├── css
│   ├── js
│   ├── images
│   ├── books.jsp
│   ├── members.jsp
│   ├── dashboard.jsp
│   ├── issueBook.jsp
│   ├── returnBook.jsp
│   ├── login.jsp
│   └── WEB-INF
│         web.xml
│
└── database
      library.sql
```

---

# 💾 Database

The project uses **MySQL** as the relational database.

### Main Tables

- Books
- Members
- Issue_Books
- Admin

---

## Books Table

| Column | Type |
|---------|------|
| book_id | INT |
| title | VARCHAR |
| author | VARCHAR |
| category | VARCHAR |
| quantity | INT |
| available | INT |

---

## Members Table

| Column | Type |
|---------|------|
| member_id | INT |
| name | VARCHAR |
| email | VARCHAR |
| phone | VARCHAR |
| address | VARCHAR |

---

## Issue_Books Table

| Column | Type |
|---------|------|
| issue_id | INT |
| member_id | INT |
| book_id | INT |
| issue_date | DATE |
| return_date | DATE |
| status | VARCHAR |

---

# ⚙️ Prerequisites

Before running the project, make sure the following software is installed:

- Java JDK 8 or above
- Apache Tomcat 9+
- MySQL Server
- MySQL Workbench
- Eclipse IDE / IntelliJ IDEA
- Maven (Optional)

---

# 📥 Installation

## 1. Clone the Repository

```bash
git clone https://github.com/yourusername/library-management-system.git
```

---

## 2. Import Project

Open the project in:

- Eclipse IDE
- IntelliJ IDEA

Import as:

```
Dynamic Web Project
```

---

## 3. Create Database

Open MySQL.

Create a database.

```sql
CREATE DATABASE library_db;
```

Import the SQL file.

```
library.sql
```

---

## 4. Configure Database

Edit the database configuration file.

```java
String url = "jdbc:mysql://localhost:3306/library_db";
String username = "root";
String password = "your_password";
```

---

## 5. Configure Tomcat

- Add Apache Tomcat Server
- Deploy the project
- Start the server

---

## 6. Run

Open browser

```
http://localhost:8080/LibraryManagementSystem
```

---

# 📂 Project Workflow

```
User

↓

JSP Page (View)

↓

Servlet (Controller)

↓

DAO Layer

↓

MySQL Database

↓

DAO

↓

Servlet

↓

JSP Response
```

---

# 📸 Screenshots

### Login Page

```
(Add Screenshot Here)
```

### Dashboard

```
(Add Screenshot Here)
```

### Manage Books

```
(Add Screenshot Here)
```

### Manage Members

```
(Add Screenshot Here)
```

### Issue Book

```
(Add Screenshot Here)
```

### Return Book

```
(Add Screenshot Here)
```

---

# 📚 Libraries Used

- JDBC Driver
- JSTL
- Servlet API
- MySQL Connector/J
- Bootstrap

---

# 🎯 Future Improvements

- Barcode Scanner Integration
- QR Code Support
- Email Notifications
- Fine Calculation
- Online Book Reservation
- PDF Report Generation
- Role-Based Authentication
- REST API Integration
- Cloud Database Support

---

# 🔒 Security Features

- MVC Architecture
- Input Validation
- SQL Injection Prevention using Prepared Statements
- Session Management
- Authentication
- Authorization

---

# 🧪 Testing

- CRUD Testing
- Database Connectivity Testing
- Form Validation
- Search Testing
- Authentication Testing
- Issue & Return Testing

---

# 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create a new branch

```bash
git checkout -b feature-name
```

3. Commit your changes

```bash
git commit -m "Added new feature"
```

4. Push to GitHub

```bash
git push origin feature-name
```

5. Open a Pull Request

---

# 👨‍💻 Author

**Pranav Gohil**

- Java Developer
- Full Stack Developer
- Machine Learning Enthusiast

---

# 📄 License

This project is licensed under the MIT License.

---

## ⭐ If you found this project useful, don't forget to star the repository!
