import java.sql.*;
import java.util.*;

public class MemberDAO {

    public void addMember(String name) {
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO members(name) VALUES(?)")) {

            stmt.setString(1, name);
            stmt.executeUpdate();
            System.out.println("Member added!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Member> getAllMembers() {
        List<Member> list = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM members")) {

            while (rs.next()) {
                list.add(new Member(
                        rs.getInt("id"),
                        rs.getString("name")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
