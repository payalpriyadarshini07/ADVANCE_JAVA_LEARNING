package dao;

import entity.Teacher;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class TeacherService {

    private static Connection con;

    static {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/javademo",
                    "root",
                    "Password"
            );

            System.out.println("DATABASE CONNECTED SUCCESSFULLY");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int register(Teacher teacher) {

        String sql = "INSERT INTO teacher_data " +
                "(teacher_id, teacher_name, subject) " +
                "VALUES (?, ?, ?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, teacher.getTeacher_id());
            ps.setString(2, teacher.getTeacher_name());
            ps.setString(3, teacher.getSubject());

            int result = ps.executeUpdate();

            System.out.println("Rows inserted = " + result);

            ps.close();

            return result;

        } catch (Exception e) {

            e.printStackTrace();
            return 0;
        }
    }
}