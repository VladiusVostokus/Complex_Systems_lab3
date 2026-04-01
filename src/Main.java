import java.sql.*;

public class Main {
    static String URL = "jdbc:h2:mem:test";
    static String CREATE_TABLE = """
            CREATE TABLE IF NOT EXIST User(
                id INT AUTO_INCREMETN PRIMARY KEY,
                first_name     VARCHAR(20),
                last_name      VARCHAR(25),
                house_number INT,
                email           VARCHAR(25),
                phone_number   VARCHAR(20),
        """;

    public static void main() throws SQLException {
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = DriverManager.getConnection(URL, "sa", "");
            stmt = conn.createStatement();
            if (conn != null) {
                System.out.print("Connect to database");
            }
            stmt.execute(CREATE_TABLE);
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            conn.close();
        }
    }
}
