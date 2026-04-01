import java.sql.*;

public class Main {
    static String URL = "jdbc:h2:mem:test";
    static String CREATE_TABLE = """
            CREATE TABLE IF NOT EXISTS Users (
                id INT AUTO_INCREMENT PRIMARY KEY,
                first_name     VARCHAR(20),
                last_name      VARCHAR(25),
                house_number INT,
                email           VARCHAR(25),
                phone_number   VARCHAR(20)
            )
        """;
    static String INSERT_VALUE = """
            INSERT INTO Users(first_name) VALUES('Vlad');
            """;
    static String SELECT = """
            SELECT * FROM Users;
            """;
    public static void main() throws SQLException {
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = DriverManager.getConnection(URL, "sa", "");
            stmt = conn.createStatement();
            if (conn != null) {
                System.out.print("Connect to database\n");
            }
            stmt.execute(CREATE_TABLE);
            stmt.executeUpdate(INSERT_VALUE);
            ResultSet result = stmt.executeQuery(SELECT);
            while(result.next()) {
                System.out.print(result.getInt("id"));
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
