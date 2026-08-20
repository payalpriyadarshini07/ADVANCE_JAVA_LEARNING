package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginService {

    private Connection con;

    public LoginService() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/AdvanceJava",
                    "root",
                    "Password" // Ensure password matches your MySQL root password
            );
            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean login(String regd_no, String email) {

        // FIX: Changed table from 'student_data1' to 'student'
        // FIX: Changed column from 'regno' to 'regd_no'
        String sql = "SELECT * FROM student WHERE regd_no = ? AND email = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, regd_no);
            ps.setString(2, email);

            ResultSet rs = ps.executeQuery();
            boolean result = rs.next();

            rs.close();
            ps.close();

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}