package dao;

import entity.Student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentService {

    private static Connection con;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/AdvanceJava",
                    "root",
                    "Password"
            );

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int register(Student student) {

        String sql = "INSERT INTO student " +
                "(id, name, email, regd_no, domain, institute) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getRegd_no());
            ps.setString(5, student.getDomain());
            ps.setString(6, student.getInstitute());

            int result = ps.executeUpdate();

            System.out.println("Rows inserted: " + result);

            ps.close();

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}