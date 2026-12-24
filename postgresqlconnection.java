
package org.sandesh;

import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String url = "jdbc:postgresql://localhost:5432/sandesh";
    static String username = "postgres";
    static String password = "admin123";


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // Create Student
    public static void create() {

        try (Connection con = getConnection()) {

            System.out.println("Create Operation");

            System.out.print("Enter Roll No: ");
            int rollno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Score: ");
            float score = sc.nextFloat();

            String query = "INSERT INTO student(student_id, student_name, marks) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, rollno);
            ps.setString(2, name);
            ps.setFloat(3, score);

            ps.executeUpdate();

            ps.close();

            System.out.println("Insert Successfully!");

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    // List Students
    public static void list() {

        try (Connection con = getConnection()) {

            System.out.println("\nStudent List");

            String query = "SELECT * FROM student";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("Roll No\tName\tMarks");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + "\t" +
                                rs.getString("student_name") + "\t" +
                                rs.getFloat("marks")
                );
            }

            rs.close();
            ps.close();

        } catch (Exception ex) {

        }
    }

    // Search Student
    public static void search() {

        try (Connection con = getConnection()) {

            System.out.println("\nSearch Student");

            System.out.print("Enter Roll No: ");
            int rollno = sc.nextInt();

            String query = "SELECT * FROM student WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, rollno);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Student Found!");

                System.out.println("Roll No: " +
                        rs.getInt("student_id"));

                System.out.println("Name: " +
                        rs.getString("student_name"));

                System.out.println("Marks: " +
                        rs.getFloat("marks"));

            } else {
                System.out.println("Student Not Found!");
            }

            rs.close();
            ps.close();

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    // Update Student
    public static void update() {

        try (Connection con = getConnection()) {

            System.out.println("\nUpdate Student");

            System.out.print("Enter Roll No: ");
            int rollno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Marks: ");
            float marks = sc.nextFloat();

            String query = "UPDATE student SET student_name = ?, marks = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setFloat(2, marks);
            ps.setInt(3, rollno);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

            ps.close();

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    // Main Method
    public static void main(String[] args) {

        try (Connection con = getConnection()) {
            System.out.println("PostgreSQL Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("Connection Failed!");
            System.out.println(e.getMessage());
            return;
        }

        int ch = 1;

        while (ch != 0) {

            System.out.println("\n1. Create");
            System.out.println("2. List");
            System.out.println("3. Search");
            System.out.println("4. Update");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {

                case 1:
                    create();
                    break;

                case 2:
                    list();
                    break;

                case 3:
                    search();
                    break;

                case 4:
                    update();
                    break;

                case 0:
                    System.out.println("Exit Successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}

