package com.payal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BatchProcess {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/javademo";
        String username = "root";
        String password = "Password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student_data VALUES (?, ?, ?)"
            );

            // First record
            ps.setInt(1, 98);
            ps.setString(2, "Payal");
            ps.setString(3, "st");
            ps.addBatch();

            // Second record
            ps.setInt(1, 99);
            ps.setString(2, "Paii");
            ps.setString(3, "ml");
            ps.addBatch();

            // Execute batch
            int[] rows = ps.executeBatch();

            // Print result
            for (int data : rows) {
                System.out.print(data + "|");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}