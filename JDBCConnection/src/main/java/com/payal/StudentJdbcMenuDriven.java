package com.payal;

import java.sql.*;
import java.util.Scanner;

public class StudentJdbcMenuDriven {

    static final String URL = "jdbc:mysql://localhost:3306/javademo";
    static final String USER = "root";
    static final String PASSWORD = "Password";

    static Scanner sc = new Scanner(System.in);
    static Connection con;
    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println(" Database Connected Successfully ");

            while (true) {

                System.out.println("\n========= STUDENT PORTAL MENUDRIVEN =========");
                System.out.println("1. Insert Student");
                System.out.println("2. Update Student");
                System.out.println("3. Delete Student");
                System.out.println("4. Display All Students");
                System.out.println("5. Search Student");
                System.out.println("6. Batch Processing");
                System.out.println("7. Transaction");
                System.out.println("8. Order By");
                System.out.println("9. Group By");
                System.out.println("10. Having");
                System.out.println("11. Exit");

                System.out.print("\nEnter your choice : ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        insertStudent();
                        break;

                    case 2:
                        updateStudent();
                        break;

                    case 3:
                        deleteStudent();
                        break;

                    case 4:
                        displayStudents();
                        break;

                    case 5:
                        searchStudent();
                        break;

                    case 6:
                        batchProcessing();
                        break;

                    case 7:
                        transactionDemo();
                        break;

                    case 8:
                        orderBy();
                        break;

                    case 9:
                        groupByDemo();
                        break;

                    case 10:
                        havingDemo();
                        break;

                    case 11:
                        con.close();
                        System.out.println("Thank You!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public static void insertStudent() {

        try {

            String query = "INSERT INTO student_datajdbc VALUES(?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Student Domain : ");
            String domain = sc.nextLine();

            System.out.print("Enter Student Age : ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Email : ");
            String email = sc.nextLine();

            System.out.print("Enter Student Phone : ");
            String phone = sc.nextLine();

            System.out.print("Enter Student City : ");
            String city = sc.nextLine();

            System.out.print("Enter Student CGPA : ");
            double cgpa = sc.nextDouble();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, domain);
            ps.setInt(4, age);
            ps.setString(5, email);
            ps.setString(6, phone);
            ps.setString(7, city);
            ps.setDouble(8, cgpa);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Inserted Successfully!");
            } else {
                System.out.println("\nInsertion Failed!");
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }

    }
    public static void updateStudent() {

        try {

            String query = "UPDATE student_datajdbc SET email=?, phone=?, city=?, cgpa=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.print("Enter Student ID to Update : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Email : ");
            String email = sc.nextLine();

            System.out.print("Enter New Phone : ");
            String phone = sc.nextLine();

            System.out.print("Enter New City : ");
            String city = sc.nextLine();

            System.out.print("Enter New CGPA : ");
            double cgpa = sc.nextDouble();

            ps.setString(1, email);
            ps.setString(2, phone);
            ps.setString(3, city);
            ps.setDouble(4, cgpa);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Updated Successfully!");
            } else {
                System.out.println("\nStudent ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }

    }
    public static void deleteStudent() {

        try {

            String query = "DELETE FROM student_datajdbc WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.print("Enter Student ID to Delete : ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Deleted Successfully!");
            } else {
                System.out.println("\nStudent ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }

    }
    public static void displayStudents() {

        try {

            String query = "SELECT * FROM student_datajdbc";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n---------------------------------------------------------------------------------------------------------------");
            System.out.printf("%-5s %-15s %-12s %-5s %-30s %-15s %-15s %-5s\n",
                    "ID", "NAME", "DOMAIN", "AGE", "EMAIL", "PHONE", "CITY", "CGPA");
            System.out.println("---------------------------------------------------------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-5d %-15s %-12s %-5d %-30s %-15s %-15s %-5.2f\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("domain"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("city"),
                        rs.getDouble("cgpa"));
            }

            System.out.println("---------------------------------------------------------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }

    }
    public static void searchStudent() {

        try {

            String query = "SELECT * FROM student_datajdbc WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== STUDENT DETAILS ==========");

                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Domain  : " + rs.getString("domain"));
                System.out.println("Age     : " + rs.getInt("age"));
                System.out.println("Email   : " + rs.getString("email"));
                System.out.println("Phone   : " + rs.getString("phone"));
                System.out.println("City    : " + rs.getString("city"));
                System.out.println("CGPA    : " + rs.getDouble("cgpa"));

                System.out.println("=====================================");

            } else {

                System.out.println("\nStudent Not Found!");

            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }

    }
    public static void batchProcessing() {

        try {

            Statement st = con.createStatement();

            st.addBatch("INSERT INTO student_datajdbc VALUES (201,'Aman','Java',22,'aman@gmail.com','9991112222','Cuttack',8.80)");

            st.addBatch("INSERT INTO student_datajdbc VALUES (202,'Priya','Python',21,'priya@gmail.com','9991113333','Puri',9.10)");

            st.addBatch("UPDATE student_datajdbc SET city='Bhubaneswar' WHERE id=101");

            st.addBatch("DELETE FROM student_datajdbc WHERE id=104");

            int result[] = st.executeBatch();

            System.out.println("\nBatch Executed Successfully.");

            for (int i = 0; i < result.length; i++) {
                System.out.println("Query " + (i + 1) + " executed successfully.");
            }

        } catch (BatchUpdateException e) {

            System.out.println("Batch Update Error: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("SQL Error: " + e.getMessage());

        }

    }
    public static void transactionDemo() {

        Savepoint sp = null;

        try {

            // Disable Auto Commit
            con.setAutoCommit(false);

            String query = "UPDATE student_datajdbc SET cgpa=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            // Update Student 101
            ps.setDouble(1, 9.50);
            ps.setInt(2, 101);
            ps.executeUpdate();

            System.out.println("Student 101 Updated Successfully.");

            // Create Savepoint
            sp = con.setSavepoint("SP1");

            System.out.println("Savepoint Created.");

            // Update Student 102
            ps.setDouble(1, 8.90);
            ps.setInt(2, 102);
            ps.executeUpdate();

            System.out.println("Student 102 Updated Successfully.");

            // Uncomment the next line to test rollback to savepoint
            // int x = 10 / 0;

            // Update Student 103
            ps.setDouble(1, 9.20);
            ps.setInt(2, 103);
            ps.executeUpdate();

            System.out.println("Student 103 Updated Successfully.");

            // Commit all changes
            con.commit();

            System.out.println("\nTransaction Committed Successfully!");

            // Enable Auto Commit
            con.setAutoCommit(true);

        } catch (Exception e) {

            try {

                if (sp != null) {

                    con.rollback(sp);

                    System.out.println("\nRolled Back to Savepoint.");

                    // Commit the changes before the savepoint
                    con.commit();

                    System.out.println("Changes before Savepoint are Saved.");

                } else {

                    con.rollback();

                    System.out.println("\nTransaction Failed!");
                    System.out.println("All Changes Rolled Back.");

                }

                con.setAutoCommit(true);

            } catch (SQLException ex) {

                ex.printStackTrace();

            }

        }

    }
    public static void orderBy() {

        try {

            System.out.println("\n========= ORDER BY =========");
            System.out.println("1. Name (A-Z)");
            System.out.println("2. Name (Z-A)");
            System.out.println("3. CGPA (High to Low)");
            System.out.println("4. CGPA (Low to High)");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            String query = "";

            switch (choice) {

                case 1:
                    query = "SELECT * FROM student_datajdbc ORDER BY name ASC";
                    break;

                case 2:
                    query = "SELECT * FROM student_datajdbc ORDER BY name DESC";
                    break;

                case 3:
                    query = "SELECT * FROM student_datajdbc ORDER BY cgpa DESC";
                    break;

                case 4:
                    query = "SELECT * FROM student_datajdbc ORDER BY cgpa ASC";
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    return;
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n---------------------------------------------------------------------------------------------------------------");
            System.out.printf("%-5s %-15s %-12s %-5s %-30s %-15s %-15s %-5s\n",
                    "ID", "NAME", "DOMAIN", "AGE", "EMAIL", "PHONE", "CITY", "CGPA");
            System.out.println("---------------------------------------------------------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-5d %-15s %-12s %-5d %-30s %-15s %-15s %-5.2f\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("domain"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("city"),
                        rs.getDouble("cgpa"));
            }

            System.out.println("---------------------------------------------------------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
    public static void groupByDemo() {

        try {

            System.out.println("\n===== GROUP BY =====");
            System.out.println("1. Group By City");
            System.out.println("2. Group By Domain");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            String query = "";

            switch (choice) {

                case 1:
                    query = "SELECT city, COUNT(*) AS totalStudents FROM student_datajdbc GROUP BY city";
                    break;

                case 2:
                    query = "SELECT domain, COUNT(*) AS totalStudents FROM student_datajdbc GROUP BY domain";
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    return;
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println();

            if (choice == 1) {

                System.out.printf("%-20s %-20s\n", "CITY", "TOTAL STUDENTS");
                System.out.println("-------------------------------------------");

                while (rs.next()) {

                    System.out.printf("%-20s %-20d\n",
                            rs.getString("city"),
                            rs.getInt("totalStudents"));
                }

            } else {

                System.out.printf("%-20s %-20s\n", "DOMAIN", "TOTAL STUDENTS");
                System.out.println("-------------------------------------------");

                while (rs.next()) {

                    System.out.printf("%-20s %-20d\n",
                            rs.getString("domain"),
                            rs.getInt("totalStudents"));
                }

            }

        } catch (SQLException e) {

            System.out.println("Error : " + e.getMessage());

        }

    }
    public static void havingDemo() {

        try {

            System.out.println("\n===== HAVING CLAUSE =====");
            System.out.print("Show cities having at least how many students? : ");

            int limit = sc.nextInt();

            String query = "SELECT city, COUNT(*) AS totalStudents " +
                    "FROM student_datajdbc " +
                    "GROUP BY city " +
                    "HAVING COUNT(*) >= ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, limit);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--------------------------------------");
            System.out.printf("%-20s %-15s\n", "CITY", "TOTAL STUDENTS");
            System.out.println("--------------------------------------");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.printf("%-20s %-15d\n",
                        rs.getString("city"),
                        rs.getInt("totalStudents"));

            }

            if (!found) {
                System.out.println("No records found.");
            }

            System.out.println("--------------------------------------");

        } catch (SQLException e) {

            System.out.println("Error : " + e.getMessage());

        }

    }
}