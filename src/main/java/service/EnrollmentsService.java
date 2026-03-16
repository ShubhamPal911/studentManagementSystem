package service;

import java.util.Scanner;



import student.dao.EnrollmentsDao;

public class EnrollmentsService {
	EnrollmentsDao enrollmentsDao = new EnrollmentsDao();

	Scanner scanner = new Scanner(System.in);
	
	public static void enrollmentmenu() {
		System.out.println("Press 1: for Adding the enrollment details");
		System.out.println("Press 2: for Updating the enrollment details");
		System.out.println("Press 3: for Deleting the enrollment details");
		System.out.println("Press 4: for Viewing the enrollment details");
		System.out.println("Press 5: for returning to Main menu");
	}
	
	public void enroll() {
		
		enrollmentmenu();
		
		int choice = scanner.nextInt();
		
		switch(choice) {
		case 1:
			enrollmentsDao.addEnroll();
		break;
		case 2:
			enrollmentsDao.updateEnroll();
		break;
		case 3:
		{
			System.out.println("Enter the Enrollment Id to delete: ");
			int id = scanner.nextInt();
		
			enrollmentsDao.deleteEnroll(id);
		break;
		}
		
		case 4:
			enrollmentsDao.viewEnroll();
		break;
		case 5:
			System.out.println("Return");
		break;
		default:
			System.out.println("Invalid Input");
		}
		
	}
	
}
