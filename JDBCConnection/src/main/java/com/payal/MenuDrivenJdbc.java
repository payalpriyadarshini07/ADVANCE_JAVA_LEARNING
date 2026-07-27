package com.payal;

import java.sql.*;
import java.util.Scanner;

public class MenuDrivenJdbc {

    static final String URL = "jdbc:mysql://localhost:3306/javademo";
    static final String USER = "root";
    static final String PASSWORD = "Password";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully...");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return;
        }

        do {

            System.out.println("\n========== EMPLOYEE MENU ==========");
            System.out.println("1. Register Employee");
            System.out.println("2. Get Employee By ID");
            System.out.println("3. Display All Employees");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("0. Exit");
            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                // Register Employee
                case 1:

                    try {

                        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

                        sc.nextLine();

                        System.out.print("Enter Employee Name : ");
                        String name = sc.nextLine();

                        System.out.print("Enter Employee Address : ");
                        String address = sc.nextLine();

                        System.out.print("Enter Employee Designation : ");
                        String designation = sc.nextLine();

                        System.out.print("Enter Employee Salary : ");
                        double salary = sc.nextDouble();

                        String query = "INSERT INTO employee(emp_name,emp_address,emp_designation,emp_salary) VALUES(?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, name);
                        ps.setString(2, address);
                        ps.setString(3, designation);
                        ps.setDouble(4, salary);

                        int row = ps.executeUpdate();

                        if (row > 0)
                            System.out.println("Employee Registered Successfully.");
                        else
                            System.out.println("Registration Failed.");

                        con.close();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                // Search Employee
                case 2:

                    try {

                        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

                        System.out.print("Enter Employee ID : ");
                        int id = sc.nextInt();

                        String query = "SELECT * FROM employee WHERE emp_id=?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setInt(1, id);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {

                            System.out.println("\nEmployee Details");
                            System.out.println("-----------------------------");
                            System.out.println("ID : " + rs.getInt("emp_id"));
                            System.out.println("Name : " + rs.getString("emp_name"));
                            System.out.println("Address : " + rs.getString("emp_address"));
                            System.out.println("Designation : " + rs.getString("emp_designation"));
                            System.out.println("Salary : " + rs.getDouble("emp_salary"));

                        } else {

                            System.out.println("Employee Not Found.");

                        }

                        con.close();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                // Display All Employees
                case 3:

                    try {

                        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

                        String query = "SELECT * FROM employee";

                        PreparedStatement ps = con.prepareStatement(query);

                        ResultSet rs = ps.executeQuery();

                        System.out.println("\n--------------------------------------------------------------");
                        System.out.printf("%-5s %-20s %-20s %-15s %-10s\n",
                                "ID", "NAME", "ADDRESS", "DESIGNATION", "SALARY");
                        System.out.println("--------------------------------------------------------------");

                        while (rs.next()) {

                            System.out.printf("%-5d %-20s %-20s %-15s %-10.2f\n",
                                    rs.getInt("emp_id"),
                                    rs.getString("emp_name"),
                                    rs.getString("emp_address"),
                                    rs.getString("emp_designation"),
                                    rs.getDouble("emp_salary"));

                        }

                        con.close();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                // Update Employee
                case 4:

                    try {

                        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

                        System.out.print("Enter Employee ID : ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter New Name : ");
                        String name = sc.nextLine();

                        System.out.print("Enter New Address : ");
                        String address = sc.nextLine();

                        System.out.print("Enter New Designation : ");
                        String designation = sc.nextLine();

                        System.out.print("Enter New Salary : ");
                        double salary = sc.nextDouble();

                        String query = "UPDATE employee SET emp_name=?, emp_address=?, emp_designation=?, emp_salary=? WHERE emp_id=?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, name);
                        ps.setString(2, address);
                        ps.setString(3, designation);
                        ps.setDouble(4, salary);
                        ps.setInt(5, id);

                        int row = ps.executeUpdate();

                        if (row > 0)
                            System.out.println("Employee Updated Successfully.");
                        else
                            System.out.println("Employee Not Found.");

                        con.close();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                // Delete Employee
                case 5:

                    try {

                        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

                        System.out.print("Enter Employee ID : ");
                        int id = sc.nextInt();

                        String query = "DELETE FROM employee WHERE emp_id=?";

                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setInt(1, id);

                        int row = ps.executeUpdate();

                        if (row > 0)
                            System.out.println("Employee Deleted Successfully.");
                        else
                            System.out.println("Employee Not Found.");

                        con.close();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;

                case 0:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while (choice != 0);

        sc.close();
    }
}