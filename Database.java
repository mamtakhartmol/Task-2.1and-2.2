import java.sql.*;

public class Database {
    private static final String URL = "jdbc:sqlite:library.db";

    static {
        try {
            // 🔥 IMPORTANT: Load SQLite JDBC Driver
            Class.forName("org.sqlite.JDBC");

            Connection conn = DriverManager.getConnection(URL);
            Statement stmt = conn.createStatement();

            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS books (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, author TEXT, available INTEGER DEFAULT 1)");
            stmt.execute("CREATE TABLE IF NOT EXISTS members (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT)");
            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS borrow (book_id INTEGER, member_id INTEGER, borrow_date TEXT, return_date TEXT)");

            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        try {
            // 🔥 Again Load Driver (safe)
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite Driver NOT found!");
        }
        return DriverManager.getConnection(URL);
    }
}
