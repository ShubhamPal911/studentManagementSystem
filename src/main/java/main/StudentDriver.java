package main;

import java.util.Scanner;

import service.CourseService;
import service.EnrollmentsService;
import service.StudentService;

public class StudentDriver {
	
	static {
	System.out.println("Hello! myself Shubham Pal.");
	}
	
	
	
	public static void welcome() {
		System.out.println("Press 1: for Student Menu");
		System.out.println("Press 2: for Course Menu");
		System.out.println("Press 3: for Enrollment Menu");
		System.out.println("Press 4: to Exit");
		System.out.println("");
	}
	
	public static Scanner sc = new Scanner(System.in);
	
	
	public static void main(String[] args) {
		StudentService studentService = new StudentService();
		CourseService courseService = new CourseService();
		EnrollmentsService enrollmentsService = new EnrollmentsService();
		
		
		
		
		
			
		
		
//		boolean isboolean = false;
		while(true) {
			System.out.println("WELCOME TO STUDENT MANAGEMENT SYSTEM");
			welcome();
			
			System.out.println("Select the Menu:");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1: 
				studentService.student();
				break;
			case 2:
				courseService.course();
			    break;
			case 3: 
				enrollmentsService.enroll();
				break;
			case 4:
				System.out.println("User Exited");
				break;
			default:
				System.out.println("Invalid Input");
				break;
				
			}
			
		}
			
		
		

	       
	}
}
