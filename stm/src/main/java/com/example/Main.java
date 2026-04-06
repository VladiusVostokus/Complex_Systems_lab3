package com.example;

import java.sql.*;

public class Main {
    static String URL = "jdbc:h2:mem:test;DB_CLOSE_DELAY=-1";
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

        String INSERT_VALUE = """
            INSERT INTO Users(first_name, last_name, house_number) VALUES(?, ?, ?);
            """;
        String UPDATE_VALUE = """
            UPDATE Users SET house_number = ?
        """;
        String[] QUERIES = {INSERT_VALUE, UPDATE_VALUE};
        conn = DriverManager.getConnection(URL, "sa", "");

        int n = 4;

        T t1 = new T(conn, QUERIES, firstNames, lastNames, n, 1);
        T t2 = new T(conn, QUERIES, firstNames, lastNames, n, 2);
        T t3 = new T(conn, QUERIES, firstNames, lastNames, n, 3);
        T t4 = new T(conn, QUERIES, firstNames, lastNames, n, 4);
        try {
            stmt = conn.createStatement();
            if (conn != null) {
                System.out.print("Connect to database\n");
            }
            stmt.execute(CREATE_TABLE);
            long startTime = System.currentTimeMillis();
            t1.start();
            t2.start();
            t3.start();
            t4.start();

            t1.join();
            t2.join();
            t3.join();
            t4.join();
            long endTime = System.currentTimeMillis();
            long time = (endTime - startTime);
            System.out.println("================TOTAL TIME===================");
            System.out.printf("%d ms\n", time);
            if (n <= 4) {
                ResultSet result = stmt.executeQuery(SELECT);
                while(result.next()) {
                    System.out.print(result.getString("first_name") + " ");
                }
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
