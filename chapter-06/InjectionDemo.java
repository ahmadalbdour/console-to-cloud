// Section 6.9: why we NEVER build SQL by gluing strings, and how PreparedStatement fixes it.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InjectionDemo {
    public static void main(String[] args) throws SQLException {
        String typed = "nobody@x.com' OR '1'='1";          // what an attacker types in the "email" box
        try (Connection con = DriverManager.getConnection(System.getenv("COURSEORCHARD_DB_URL"),
                System.getenv("COURSEORCHARD_DB_USER"), System.getenv("COURSEORCHARD_DB_PASSWORD"))) {

            String sql = "SELECT full_name, role FROM users WHERE email = '" + typed + "'";   // WRONG
            System.out.println("glued SQL: " + sql);
            try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.println("  found: " + rs.getString(1) + " (" + rs.getString(2) + ")");
                }
            }

            System.out.println("with PreparedStatement:");                                    // RIGHT
            try (PreparedStatement ps = con.prepareStatement("SELECT full_name, role FROM users WHERE email = ?")) {
                ps.setString(1, typed);                    // the whole text is ONE value, never SQL
                try (ResultSet rs = ps.executeQuery()) {
                    int n = 0;
                    while (rs.next()) {
                        n++;
                    }
                    System.out.println("  found: " + n + " users");
                }
            }
        }
    }
}
