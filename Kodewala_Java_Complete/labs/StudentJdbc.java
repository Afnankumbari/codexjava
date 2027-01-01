import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class StudentJdbc {
    static int insert(java.sql.Connection connection, int id, String name, String address)
            throws java.sql.SQLException {
        String sql = "INSERT INTO students (id, name, address) VALUES (?, ?, ?)";
        try (var ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, address);
            return ps.executeUpdate();
        }
    }
    public static void main(String[] args) throws Exception {
        String url = System.getenv("LAB_JDBC_URL");
        if (url == null) {
            System.out.println("No database configured");
            return;
        }
        try (var c = java.sql.DriverManager.getConnection(url,
                System.getenv("LAB_USER"), System.getenv("LAB_PASSWORD"))) {
            c.setAutoCommit(false);
            try { System.out.println(insert(c, 101, "Afnan", "Gokak")); }
            finally { c.rollback(); } // disposable demo, leave no inserted row
        }
    }
}
