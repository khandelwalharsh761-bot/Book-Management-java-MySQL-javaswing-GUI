Book Management System
A desktop application built with Java Swing for the GUI and MySQL for persistent data storage, connected via JDBC. It lets you add, view, update, and delete book records through a simple tabbed interface, with all data stored and retrieved from a MySQL database.

📋 Features
1.Insert Book Records — Add new books with ID, Title, Price, Author, and Publisher
2.View Records — See all books in a scrollable table
3.Update Records — Edit book details directly in the table and save changes to the database
4.Delete Records — Select a row and remove it from the database
5.Automatically creates the MySQL database (db4) and book table on first run if they don't already exist
6.Duplicate Book ID protection with error dialog

🛠️ Tech Stack
*Language: Java
*GUI Framework: Java Swing
*Database: MySQL
*Connectivity: JDBC

🚀 Getting Started
Prerequisites
JDK 8 or above installed
MySQL Server installed and running (this project uses MySQL as its database)
MySQL JDBC Driver (Connector/J) added to your project's classpath — download it from the official MySQL site, or if using Maven, add:
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.x.x</version>
</dependency>

Installation & Run
1.Clone the repository
  git clone https://github.com/your-username/book-management-system.git
  cd book-management-system
2.Open the project in your preferred IDE (IntelliJ IDEA, Eclipse, or NetBeans)
3.Update your MySQL credentials in BookFrame.java inside the getConnectionFromMySQL() method:
  String url="jdbc:mysql://localhost:3306";
  String username="root";
  String password="your_password_here";
⚠️ Note: Never commit real database passwords to GitHub. Consider moving credentials to a config file or environment variable before pushing.

4.Compile and run the project
  javac brm/*.java
  java brm.BookFrame
The app will automatically create the db4 database and book table if they don't already exist.
🖥️ How to Use
Insert a Book

Go to the Insert tab
Fill in Book ID, Title, Price, Author, and Publisher
Click Save
View / Update a Book

Go to the View tab to see all books in a table
Double-click a cell to edit it directly
Click Update Book to save your changes to the database
Delete a Book

Select a row in the table
Click Delete Book
📂 Project Structure
book-management-system/
├── brm/
│   ├── BookFrame.java   # Main GUI + database logic
│   └── Book.java        # Book model class
└── README.md
🤝 Contributing
Contributions, issues, and feature requests are welcome! Feel free to check the issues page.

📄 License
This project is open source and available under the MIT License.

👤 Author
Harsh Khandelwal

*Email: khandelwalharsh761@gmail.com
*LinkedIn: harsh-khandelwal
*LeetCode: har_7221
