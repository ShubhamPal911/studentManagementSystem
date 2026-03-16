package student.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;



public class EnrollmentsDao {
	 Connection con;
	 Scanner sc = new Scanner(System.in);

	    public EnrollmentsDao() {

	        try {

	            con = DriverManager.getConnection(
	                    "jdbc:postgresql://localhost:5432/studentManagementSystem",
	                    "postgres",
	                    "root"
	            );

	        } catch(Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // ADD ENROLLMENT
	    public void addEnroll() {
	    	

	        try {

	            String sql = "INSERT INTO enrollments VALUES (?, ?, ?)";

	            PreparedStatement ps = con.prepareStatement(sql);
	            
	            System.out.print("Enter the enrollment Id: ");
				int id = sc.nextInt();
				
				System.out.print("Enter the enrollemtn grade: ");
				String grade = sc.next();
				
				System.out.print("Enter the enrollment ecredits: ");
				int credits = sc.nextInt();			
				

	            ps.setInt(1, id);
	            ps.setString(2, grade);
	            ps.setInt(3, credits);

	            ps.executeUpdate();

	            System.out.println("Enrollment Added");

	        } catch(Exception ex) {
	            ex.printStackTrace();
	        }
	    }
	    
	    public void updateEnroll() {
			// TODO Auto-generated method stub
			try {

	            String sql = "UPDATE enrollments SET egrade = ? , ecredits = ? WHERE eid = ? ";

	            PreparedStatement ps = con.prepareStatement(sql);
	            
	            System.out.print("Enter the enroolemnt Id , u want to update: ");
				int id = sc.nextInt();
				
				System.out.print("Update the enrollment grade: ");
				String grade = sc.next();
				
				System.out.print("Update the enrollment credits: ");
				int credits = sc.nextInt();			
				
				ps.setString(1, grade);
				ps.setInt(2, credits);
				ps.setInt(3, id);
			
			
			int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Course Updated Successfully");
	        } else {
	            System.out.println("Course ID not found");
	        }
          
            con.close();
            
			
	        } catch(Exception ex) {
	            ex.printStackTrace();
	        }
		}

	    // VIEW ENROLLMENTS
	    public void viewEnroll() {

	        try {

	            String sql = "SELECT * FROM enrollments";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ResultSet rs = ps.executeQuery();
	            
	            System.out.println("EID\tEGRADE\tECREDITS");
	            
	            while(rs.next()) {

	                int eid = rs.getInt("eid");
	                String grade = rs.getString("egrade");
	                int credits = rs.getInt("ecredits");

	                System.out.println(eid + " \t" + grade + "\t " + credits);
	            }

	            
	        } catch(Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // DELETE ENROLLMENT
	    public void deleteEnroll(int eid) {
	    	
				try {
					Class.forName("org.postgresql.Driver");
				
			
			
			
			try (Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/studentManagementSystem",
					"postgres",
					"root");
					) 

	        {

	            String sql = "DELETE FROM enrollments WHERE eid = ?";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setInt(1, eid);

	            int rows = ps.executeUpdate();

	            if(rows > 0)
	                System.out.println("Enrollment Deleted");
	            else
	                System.out.println("Enrollment Not Found");

	        } 
			
				}catch(ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	    }
}
