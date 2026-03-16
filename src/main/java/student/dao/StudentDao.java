package student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Scanner;

import main.StudentDriver;

public class StudentDao {
	Scanner scanner = StudentDriver.sc;
    // ADD STUDENT
    public void addStudent() {
    	
        try {
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/studentManagementSystem",
                    "postgres",
                    "root");

            String sql = "INSERT INTO student VALUES(?,?,?,?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            

                System.out.print("Enter Student Id: ");
                int id = scanner.nextInt();

                System.out.print("Enter Student Name: ");
                String name = scanner.next();

                System.out.print("Enter Student Age: ");
                int age = scanner.nextInt();

                System.out.print("Enter Student Gender: ");
                String gender = scanner.next();

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setInt(3, age);
                ps.setString(4, gender);
            

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE STUDENT
    public void updateStudent() {

        try {
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/studentManagementSystem",
                    "postgres",
                    "root");

            String sql = "UPDATE student SET name = ?, age = ?, gender = ? WHERE id = ?";

            PreparedStatement ps = connection.prepareStatement(sql);

           

                System.out.print("Enter Student Id you want to update: ");
                int id = scanner.nextInt();

                System.out.print("Update Student Name: ");
                String name = scanner.next();

                System.out.print("Update Student Age: ");
                int age = scanner.nextInt();

                System.out.print("Update Student Gender: ");
                String gender = scanner.next();

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, gender);
                ps.setInt(4, id);
            

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student ID not found");
            }

            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE STUDENT
    public void deleteStudent() {

        try {
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/studentManagementSystem",
                    "postgres",
                    "root");

            String sql = "DELETE FROM student WHERE id = ?";

            PreparedStatement ps = connection.prepareStatement(sql);

           

                System.out.print("Enter Student Id to DELETE: ");
                int id = scanner.nextInt();

                ps.setInt(1, id);
            

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Student ID not found");
            }

            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // VIEW STUDENTS
    public void viewStudent() {

        try (Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentManagementSystem",
                "postgres",
                "root")) {

            String sql = "SELECT * FROM student";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("ID\tNAME\tAGE\tGENDER");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String gender = rs.getString("gender");

                System.out.println(id + "\t" + name + "\t" + age + "\t" + gender);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}