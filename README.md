# Library Management System

## Description
This is a Java console-based application for managing a library's book collection. It uses JDBC to connect to a MySQL database, allowing users to perform basic library operations such as adding books, issuing books to users, returning books, and listing all available books with their availability status. The application automatically creates the necessary database table if it does not exist and provides a simple menu-driven interface for interaction.

## Features
- **Add Book**: Add a new book to the library by providing its title and author.
- **Issue Book**: Issue a book to a user by entering the book's ID. The book must be available.
- **Return Book**: Return a previously issued book by entering its ID.
- **List Books**: Display a list of all books in the library, including their ID, title, author, and availability status.
- **Database Integration**: Connects to a local MySQL database named 'library'. Automatically creates the 'books' table with fields: id (auto-increment), title, author, and available (boolean).
- **Error Handling**: Includes basic error handling for database connections and invalid inputs.

## Prerequisites
- Java Development Kit (JDK) 8 or higher installed on your system.
- MySQL Server running locally (default port 3306).
- MySQL Connector/J JAR file (included: `mysql-connector-java-8.0.33.jar`).
- A MySQL user with access to create and modify databases (default: root with no password; update credentials in the code if necessary).

## Setup
1. **Install MySQL**: Ensure MySQL Server is installed and running on your local machine.
2. **Initialize the Database**: Run the provided `init.sql` script to create the database and table.
   - Using MySQL command line:
     ```bash
     mysql -u root -p < init.sql
     ```
   - Or, copy and paste the contents of `init.sql` into a MySQL client (e.g., phpMyAdmin or MySQL Workbench).
3. **Update Database Credentials**: In `LibraryManagement.java`, update the `USER` and `PASS` constants if your MySQL credentials differ from the defaults (root with empty password).
4. **Compile the Application**: Compile the Java file using the included MySQL connector JAR.
   - Command: `javac -cp mysql-connector-java-8.0.33.jar LibraryManagement.java`
5. **Run the Application**: Execute the compiled class.
   - Command: `java -cp .;mysql-connector-java-8.0.33.jar LibraryManagement`

## Usage
Upon running the application, you will see a menu with the following options:
1. **Add Book**: Enter the title and author when prompted.
2. **Issue Book**: Enter the ID of the book to issue (must be available).
3. **Return Book**: Enter the ID of the book to return.
4. **List Books**: View all books in a tabular format.
5. **Exit**: Close the application and disconnect from the database.

The application handles invalid inputs gracefully and provides feedback for each operation.

## Notes
- The application connects to MySQL with server timezone set to UTC. Ensure your MySQL server is configured accordingly.
- Recent bug fixes include adding `scanner.nextLine()` calls after integer inputs in the menu to consume newline characters, preventing input buffering issues.
- For full functionality, ensure the MySQL server is running and accessible. The application will notify if the database connection fails.
- This is a console-based application; no GUI is provided.
