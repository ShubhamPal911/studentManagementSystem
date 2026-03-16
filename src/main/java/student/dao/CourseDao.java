package student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import main.StudentDriver;

public class CourseDao {
	Scanner scanner = StudentDriver.sc;
	public void addCourse() {
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/studentManagementSystem","postgres","root");

			String sql = "INSERT INTO courses VALUES (?, ?, ?)";
			PreparedStatement ps = connection.prepareStatement(sql);
			
			 
				System.out.print("Enter the course Id: ");
				int id = scanner.nextInt();
				
				System.out.print("Enter the course name: ");
				String name = scanner.next();
				
				System.out.print("Enter the course Fees: ");
				int fees = scanner.nextInt();			
				
				ps.setInt(1, id);
				ps.setString(2, name);
				ps.setInt(3, fees);
			
			
			ps.executeUpdate();
            
            System.out.println("Record Inserted Successfully");
            
            connection.close();
		}
		catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
	}

	public void updateCourse() {
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/studentManagementSystem","postgres","root");

			String sql = "UPDATE courses SET cname = ? , cfees = ? WHERE cid = ? ";
			PreparedStatement ps = connection.prepareStatement(sql);
			
			 
				System.out.print("Enter the course Id , u want to update: ");
				int id = scanner.nextInt();
				
				System.out.print("Update the course name: ");
				String name = scanner.next();
				
				System.out.print("Update the course Fees: ");
				int fees = scanner.nextInt();			
				
				ps.setString(1, name);
				ps.setInt(2, fees);
				ps.setInt(3, id);
			
			
			int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Course Updated Successfully");
	        } else {
	            System.out.println("Course ID not found");
	        }
          
            connection.close();
		}
		catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
	}

	
//	DELETE FROM courses WHERE cid = ?
	public void deleteCourse() {
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
		
		
			try (Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/studentManagementSystem",
					"postgres",
					"root");
					) {
				
					String sql = "DELETE FROM courses WHERE cid = ? ";
				
					PreparedStatement ps = connection.prepareStatement(sql);
					
					System.out.print("Enter the course Id to DELETE: ");
					int id = scanner.nextInt();
					
					ps.setInt(1, id);
					
					int rows = ps.executeUpdate();

			        if (rows > 0) {
			            System.out.println("Course Deleted Successfully");
			        } else {
			            System.out.println("Course ID not found");
			        }
		          
//		            connection.close(); Unneccessary  But since you are using try-with-resources, Java automatically closes it.	
				}
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}

	public void viewCourse() {
		// TODO Auto-generated method stub
		try (Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/studentManagementSystem",
				"postgres",
				"root")) {
			
				String sql = "SELECT * FROM courses";
				
				Statement statement = connection.createStatement();
			
				ResultSet resultSet =	statement.executeQuery(sql);
				
				System.out.println("CID\tCNAME\t\tFEES");
				
				while(resultSet.next()) {
					int id = resultSet.getInt("cid");
		            String name = resultSet.getString("cname");
		            int fees = resultSet.getInt("cfees");

		            System.out.println(id + "\t" + name + "\t\t" + fees);
				}
				
				
				connection.close();
			}

		catch( SQLException e) {
			e.printStackTrace();
		}
	}

}
