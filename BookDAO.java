import java.sql.*;
import java.util.*;

public class BookDAO {

    public void addBook(String title, String author) {
        String sql = "INSERT INTO books(title, author) VALUES(?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.executeUpdate();
            System.out.println("Book added!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM books")) {

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("available") == 1
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void updateAvailability(int bookId, boolean available) {
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE books SET available=? WHERE id=?")) {

            stmt.setInt(1, available ? 1 : 0);
            stmt.setInt(2, bookId);
            stmt.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public Book getBook(int id) {
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM books WHERE id=?")) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("available") == 1
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}
