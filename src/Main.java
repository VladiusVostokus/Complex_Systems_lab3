import java.io.IOException;
import java.sql.*;
import java.util.Random;

public class Main {
    static String URL = "jdbc:h2:mem:test";
    static String CREATE_TABLE = """
            CREATE TABLE IF NOT EXISTS Users (
                id INT AUTO_INCREMENT PRIMARY KEY,
                first_name     VARCHAR(20),
                last_name      VARCHAR(25),
                house_number INT
            )
        """;


    static String SELECT = """
            SELECT * FROM Users;
            """;

    static String[] firstNames = {"Vlad", "Oleg", "Lena", "Senya", "Kolya", "Vitya", "Lera", "Vita", "Kostya", "Dima"};
    static String[] lastNames = {"Obama", "Trump", "Koval", "Butowski", "Moisha", "Dydar", "Spinach", "Shprota", "Mayo", "c418"};
    
    public static void main() throws SQLException {
        Connection conn = null;
        Statement stmt = null;
        Random r = new Random();

        String INSERT_VALUE = """
            INSERT INTO Users(first_name, last_name, house_number) VALUES(?, ?, ?);
            """;
        String UPDATE_VALUE = """
            UPDATE Users SET house_number = ?
        """;
        String[] QUERIES = {INSERT_VALUE, UPDATE_VALUE};
        conn = DriverManager.getConnection(URL, "sa", "");

        T t = new T(conn, QUERIES, firstNames, lastNames);
        try {
            stmt = conn.createStatement();
            if (conn != null) {
                System.out.print("Connect to database\n");
            }
            stmt.execute(CREATE_TABLE);
            //insertValues(r, INSERT_VALUE, conn);
            //updateValues(r, UPDATE_VALUE, conn);
            t.run();
            t.join();
            ResultSet result = stmt.executeQuery(SELECT);
            while(result.next()) {
                System.out.print(result.getString("first_name"));
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void insertValues(Random r, String sql, Connection c) throws SQLException {
        int houseId = generateRandom(r, 100, 1000);
        String first_name = firstNames[generateRandom(r, 0, firstNames.length - 1)];
        String last_name = firstNames[generateRandom(r, 0, lastNames.length - 1)];
        PreparedStatement s = c.prepareStatement(sql);
        s.setString(1, first_name);
        s.setString(2, last_name);
        s.setInt(3, houseId);
        s.executeUpdate();
    };

    public static void updateValues(Random r, String sql, Connection c) throws SQLException {
        int houseId = generateRandom(r, 100, 1000);
        PreparedStatement s = c.prepareStatement(sql);
        s.setInt(1, houseId);
    }

    private static int generateRandom(Random r, int rangeMin, int rangeMax) {
        int randomInt = r.nextInt(rangeMax - rangeMin + 1) + rangeMin;
        return randomInt;
    }
}
