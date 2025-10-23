import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = ""; // Update with your MySQL password if needed

    private Connection conn;

    public LibraryManagement() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Connected to database successfully.");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }



    public void addBook(String title, String author) {
        if (conn == null) {
            System.out.println("Database not connected.");
            return;
        }
        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.executeUpdate();
            System.out.println("Book added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }

    public void issueBook(int id) {
        if (conn == null) {
            System.out.println("Database not connected.");
            return;
        }
        String checkSql = "SELECT available FROM books WHERE id = ?";
        String updateSql = "UPDATE books SET available = FALSE WHERE id = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql);
             PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
            checkStmt.setInt(1, id);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getBoolean("available")) {
                updateStmt.setInt(1, id);
                updateStmt.executeUpdate();
                System.out.println("Book issued successfully.");
            } else {
                System.out.println("Book is not available or does not exist.");
            }
        } catch (SQLException e) {
            System.out.println("Error issuing book: " + e.getMessage());
        }
    }

    public void returnBook(int id) {
        if (conn == null) {
            System.out.println("Database not connected.");
            return;
        }
        String sql = "UPDATE books SET available = TRUE WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Book returned successfully.");
            } else {
                System.out.println("Book does not exist.");
            }
        } catch (SQLException e) {
            System.out.println("Error returning book: " + e.getMessage());
        }
    }

    public void listBooks() {
        if (conn == null) {
            System.out.println("Database not connected.");
            return;
        }
        String sql = "SELECT * FROM books";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("ID\tTitle\t\tAuthor\t\tAvailable");
            System.out.println("--------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%d\t%s\t\t%s\t\t%s%n",
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getBoolean("available") ? "Yes" : "No");
            }
        } catch (SQLException e) {
            System.out.println("Error listing books: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            if (conn != null) {
                conn.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        LibraryManagement lm = new LibraryManagement();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. List Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // consume invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter book author: ");
                    String author = scanner.nextLine();
                    lm.addBook(title, author);
                    break;
                case 2:
                    System.out.print("Enter book ID to issue: ");
                    try {
                        int issueId = scanner.nextInt();
                        lm.issueBook(issueId);
                        scanner.nextLine(); // consume newline
                    } catch (Exception e) {
                        System.out.println("Invalid ID. Please enter a number.");
                        scanner.nextLine(); // consume invalid input
                    }
                    break;
                case 3:
                    System.out.print("Enter book ID to return: ");
                    try {
                        int returnId = scanner.nextInt();
                        lm.returnBook(returnId);
                        scanner.nextLine(); // consume newline
                    } catch (Exception e) {
                        System.out.println("Invalid ID. Please enter a number.");
                        scanner.nextLine(); // consume invalid input
                    }
                    break;
                case 4:
                    lm.listBooks();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        lm.closeConnection();
        scanner.close();
    }
}
