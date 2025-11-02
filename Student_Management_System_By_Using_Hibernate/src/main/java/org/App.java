package org;

import java.util.Scanner;
import org.service.StudentService;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();

        System.out.println("Enter: \n 1.For Student Registration \n 2.To Update Student Email ID "
        		+ "\n 3.To Select Student Details \n 4.To Delete Student Detail \n 5.To Update Student EmailId By Using Mobile Number "
        		+ "\n 6.To Delete Student Details Using Mobile Number \n 7.To Update Student Percentage Using Stream"
        		+ " \n 8.To Update Student Percentage Using EmailId"
        		+ " \n 9.To Delete Student Detail Based On Given Percentage \n 10.To Select StudentDetails By USing Mobile Number"
        		+ " \n 11.To Select StudentDetails By Using Gender"
        		+ " \n 12.To Select StudentDetails By Using Stream Or Name Or Password Or Gender Or Emailid Or Address");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                studentService.studentRegistration();
                break;
            case 2:
                studentService.upadteStudentEmailByUsingStudentId();
                break;
            case 3:
            	studentService.selectStudentDetailsById();
            	break;
            case 4:
            	studentService.deleteStudentDetailsByUsingStudentId();
            	break;
            case 5:
            	studentService.updateStudentEmailidByUsingMobileNumber();
            	break;
            case 6:
            	studentService.deletestudentDetailsByUsingMobileNumber();
            	break;
            case 7:
            	studentService.updateStudentPercentageByUsingStream();
            	break;
            case 8:
            	studentService.updateStudentPercentageUsingEmailid();
            	break;
            case 9:
            	studentService.deleteStudentDetailsBasedOnPercentage();
            	break;
            case 10:
            	studentService.selectStudentDetailsUsingMobileNo();
            	break;
            case 11:
            	studentService.selectStudentDetailsUsingGender();
            	break;
            case 12:
            	studentService.selectStudentDetailsUsingGenderNameStreamDegreeEmailidAddress();
            	break;
            default:
                System.out.println("Invalid Request");
                break;
        }

        
    }
}
