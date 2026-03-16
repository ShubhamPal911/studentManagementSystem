package service;

import java.util.Scanner;

import student.dao.CourseDao;

public class CourseService {
	CourseDao courseDao = new CourseDao();
	
	public static void courseMenu() {
		System.out.println("Press 1: for Add the course details");
		System.out.println("Press 2: for Updating course details");
		System.out.println("Press 3: for Deleting course details");
		System.out.println("Press 4: for Viewing the course details");
		System.out.println("Press 5: for Returning to Main Menu");
	}
	
	Scanner scanner = new Scanner(System.in);
	public void course() {
		
		courseMenu();
		
		System.out.print("Select the option: ");
		
		int choice = scanner.nextInt();
		
		switch(choice) {
		case 1:
			courseDao.addCourse();
			break;
		case 2:
			courseDao.updateCourse();
			break;
		case 3:
			courseDao.deleteCourse();
			break;
		case 4:
			courseDao.viewCourse();
			break;
		case 5:
			System.out.println("Invalid Input");
			break;
		}
		
	}
	
}
