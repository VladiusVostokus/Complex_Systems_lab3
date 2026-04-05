package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Random;
import org.multiverse.api.StmUtils;

public class T extends Thread {
    private Connection conn;
    private Random rand;
    private String insert, update;
    private String[] firstNames, lastNames;
    private int N, id;
    public T(Connection c, String[] queries, String[] firstNames, String[] lastNames, int n, int id) {
        this.conn = c;
        this.rand = new Random();
        this.insert = queries[0];
        this.update = queries[1];
        this.firstNames = firstNames;
        this.lastNames = lastNames;
        this.N = n;
        this.id = id;
    }

    @Override
    public void run() {
        System.out.printf("Start thread %d\n", this.id);
        try {
            for (int i = 0; i < this.N; i++){
                this.insertValues();
                this.updateValues();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.printf("Finish thread %d\n", this.id);
    }

    public void insertValues() throws SQLException {
        int houseId = generateRandom(100, 1000);
        String first_name = this.firstNames[generateRandom( 0, firstNames.length - 1)];
        String last_name = this.lastNames[generateRandom( 0, lastNames.length - 1)];
        PreparedStatement s = conn.prepareStatement(this.insert);
        s.setString(1, first_name);
        s.setString(2, last_name);
        s.setInt(3, houseId);
        StmUtils.atomic(() -> {
            try {
                s.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    };

    public void updateValues() throws SQLException {
        int houseId = generateRandom(100, 1000);
        PreparedStatement s = conn.prepareStatement(this.update);
        s.setInt(1, houseId);
        StmUtils.atomic(() -> {
            try {
                s.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }

    private int generateRandom(int rangeMin, int rangeMax) {
        int randomInt = rand.nextInt(rangeMax - rangeMin + 1) + rangeMin;
        return randomInt;
    }
}
