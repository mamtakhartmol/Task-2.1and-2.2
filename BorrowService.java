import java.sql.*;
import java.time.LocalDate;

public class BorrowService {
    private BookDAO bookDAO = new BookDAO();

    public void borrowBook(int bookId, int memberId) {
        Book book = bookDAO.getBook(bookId);
        if (book == null || !book.isAvailable()) {
            System.out.println("Book is not available!");
            return;
        }

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO borrow(book_id, member_id, borrow_date) VALUES(?,?,?)")) {

            stmt.setInt(1, bookId);
            stmt.setInt(2, memberId);
            stmt.setString(3, LocalDate.now().toString());
            stmt.executeUpdate();
            bookDAO.updateAvailability(bookId, false);
            System.out.println("Book borrowed!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void returnBook(int bookId) {
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE borrow SET return_date=? WHERE book_id=? AND return_date IS NULL")) {

            stmt.setString(1, LocalDate.now().toString());
            stmt.setInt(2, bookId);
            stmt.executeUpdate();
            bookDAO.updateAvailability(bookId, true);
            System.out.println("Book returned!");
        } catch (Exception e) { e.printStackTrace(); }
    }
}
