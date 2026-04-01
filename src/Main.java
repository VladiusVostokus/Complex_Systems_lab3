import java.sql.*;

public class Main {
    static String URL = "jdbc:h2:mem:test";
    public static void main() throws SQLException {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, "sa", "");
            if (conn != null) {
                System.out.print("Connect to database");
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
