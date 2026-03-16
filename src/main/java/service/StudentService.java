package service;

//import java.util.Scanner;

import main.StudentDriver;
import student.dao.StudentDao;

public class StudentService {
	
	StudentDao studentDao = new StudentDao();
//	Scanner sc = new Scanner(System.in);
//	
	public static void studentmenu() {
		System.out.println("Press 1 for Adding the Student details");
		System.out.println("Press 2 for Updating the Student details");
		System.out.println("Press 3 for Deleting the Student details");
		System.out.println("Press 4 for Viewing the Student details");
		System.out.println("Press 5 to return to main menu");
	}
	
	public void student() {
		studentmenu();
		System.out.print("Select the task, to perform: ");
		int choice = StudentDriver.sc.nextInt();
		
		switch(choice) {
		case 1:
			studentDao.addStudent();
		break;
		case 2:
			studentDao.updateStudent();
		break;
		case 3:
			studentDao.deleteStudent();
		break;
		case 4:
			studentDao.viewStudent();
		break;
		case 5:
			System.out.println("Return");
		break;
		default:
			System.out.println("Invalid Input");
			break;
		}
	}
	
    
    
    
}
