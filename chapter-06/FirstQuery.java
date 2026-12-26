// Section 6.9: the 5 steps of JDBC, with try-with-resources (no Class.forName needed since JDBC 4).
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FirstQuery {
    public static void main(String[] args) throws SQLException {
        String url = System.getenv("COURSEORCHARD_DB_URL");             // jdbc:mysql://localhost:3306/courseorchard
        String user = System.getenv("COURSEORCHARD_DB_USER");
        String password = System.getenv("COURSEORCHARD_DB_PASSWORD");

        try (Connection con = DriverManager.getConnection(url, user, password);               // 1. connect
             PreparedStatement ps = con.prepareStatement(                                      // 2. prepare
                     "SELECT title, price FROM courses WHERE status = ? ORDER BY title")) {
            ps.setString(1, "PUBLISHED");                                                      // 3. bind
            try (ResultSet rs = ps.executeQuery()) {                                           // 4. execute
                while (rs.next()) {                                                            // 5. read rows
                    System.out.println(rs.getString("title") + " | " + rs.getBigDecimal("price"));
                }
            }
        }                                                                                      // all closed here
    }
}
