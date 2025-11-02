package org.service;

import java.sql.Date;
import java.util.Scanner;

import org.dao.StudentDAO;
import org.entity.StudentDetails;
import org.exception.StudentInvalidException;

public class StudentService {
	Scanner sc=new Scanner(System.in);
	StudentDAO studentDAO=new StudentDAO();
	StudentDetails studentDetails=new StudentDetails();
	public void studentRegistration()

	{
		System.out.println("Enter Student Name");
		String stuname=sc.next();
		for(int i=0;i<=stuname.length()-1;i++)
		{
			char ch=stuname.charAt(i);
			if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch==' '))
			{
				studentDetails.setStudentname(stuname);
			}
			else
				throw new StudentInvalidException("Invalid name");	
		}
		
		System.out.println("Enter the Student Age");
		int stuage=sc.nextInt();
		if(stuage>=18)
		{
			studentDetails.setStudentage(stuage);
		}
		else
		{
			throw new StudentInvalidException("Invalid Age");
		}

		
		System.out.println("Enter Student EmailID");
		String stuemailid=sc.next();
		if(stuemailid.endsWith("@gmail.com"))
		{
			studentDetails.setStudentemailid(stuemailid);
		}
		else
			throw new StudentInvalidException("Invalid EmailID");
		
		System.out.println("Enter Student Gender");
		String stugender=sc.next();
		if(stugender.equalsIgnoreCase("male")||stugender.equalsIgnoreCase("female"))
		{
			studentDetails.setStudentgender(stugender);
		}
		else
			throw new StudentInvalidException("Invalid Gender");
		
		System.out.println("Enter Student Password");
		String stupassword=sc.next();
		
		System.out.println("Enter Student Mobile Number");
		long stumba=sc.nextLong();
		if((stumba>=6000000000l && stumba<=9999999999l))
		{
			studentDetails.setStudentmobileno(stumba);
		}
		else
			throw new StudentInvalidException("Invalid Mobile Number");
		
		System.out.println("Enter Student Y.O.P");
        String stuyop=sc.next();
		
		System.out.println("Enter Student D.O.B");
		String studob=sc.next();
		
		System.out.println("Enter Student Stream");
		String stustream=sc.next();
		
		System.out.println("Enter Student Degree");
		String studegree=sc.next();
		
		System.out.println("Enter the Student Percentage");
		double stupercentage=sc.nextDouble();
		
		System.out.println("Enter the Student Address");
		String stuaddress=sc.next();
		
		
		
		
		StudentDetails studentDetails=new StudentDetails();
		studentDetails.setStudentname(stuname);
		studentDetails.setStudentage(stuage);
		studentDetails.setStudentemailid(stuemailid);
		studentDetails.setStudentgender(stugender);
		studentDetails.setStudentpassword(stupassword);
		studentDetails.setStudentmobileno(stumba);
		studentDetails.setYop(Date.valueOf(stuyop));
		studentDetails.setDob(Date.valueOf(studob));
		studentDetails.setStream(stustream);
		studentDetails.setDegree(studegree);
		studentDetails.setPercentage(stupercentage);
		studentDetails.setAddress(stuaddress);
		
		studentDAO.insertStudentDetails(studentDetails);
	}
     public void upadteStudentEmailByUsingStudentId() {
	  System.out.println("Enter the Student ID");
	  int id=sc.nextInt();
	  System.out.println("Enter the Student Emailid");
	  String newemailid=sc.next();
	  System.out.println("Re-Enter Student Emailid");
	  String confirmemailid=sc.next();
	  if(newemailid.equals(confirmemailid)) {
		  studentDAO.upadetEmalidByUsingStudentId(id, confirmemailid);
	  }
	  else {
		  System.err.println("Invalid Email ID");
	  }
	  
   }
     public void selectStudentDetailsById() {
    	 System.out.println("Enter the Student ID");
    	 int id=sc.nextInt();
    	 if(id>0) {
    		 studentDAO.selectStudentDetailsByUsingStudentid(id);
    	 }
    	 else {
    		 System.err.println("Invalid ID");
    	 }
    	 
     }
    public void deleteStudentDetailsByUsingStudentId() {
    	System.out.println("Enter Student Id");
    	int id =sc.nextInt();
    	studentDAO.deleteStudentDetailsByUsingStudentId(id);
    }
    public void updateStudentEmailidByUsingMobileNumber()
	{
		System.out.println("Enter the New Student Emailid To Update");
		String emailid=sc.next();
		System.out.println("Enter Student Mobile Number");
		long mb=sc.nextLong();
		studentDAO.updateStudentEmailidByUsingMobileNumber(emailid, mb);
	}
	
	public void deletestudentDetailsByUsingMobileNumber()
	{
		System.out.println("Enter Student Mobile Number");
		long mb=sc.nextLong();
		studentDAO.deletestudentDetailsByUsingMobileNumber(mb);
}
	public void updateStudentPercentageByUsingStream() {
		System.out.println("Enter Student Percentage");
	double percentage=sc.nextDouble();
	System.out.println("Enter Student Stream");
	String stream=sc.next();
	studentDAO.upadteStudentPercentageByUsingStream(percentage, stream);
	}
	public void updateStudentPercentageUsingEmailid()
	{
		System.out.println("Enter Student Percentage");
		double percentage=sc.nextDouble();
		System.out.println("Enter Student Emailid");
		String email=sc.next();
		studentDAO.updateStudentPercentageByUsingStudentEmailId(percentage, email);
	}
	public void deleteStudentDetailsBasedOnPercentage()
	{
		System.out.println("Enter Percentage");
		double percentage=sc.nextDouble();
		studentDAO.deleteStudentDetaiilsByUsingGivenPercentage(percentage);
	}
	public void selectStudentDetailsUsingMobileNo() {
		System.out.println("Enter Student MobileNo");
		long mb=sc.nextLong();
		studentDAO.selectStudentDetailsByUsingMobileNumber(mb);
		
	}
	public void selectStudentDetailsUsingGender() {
		System.out.println("Enter Student Gender");
		String gen=sc.next();
		studentDAO.selectStudentDetailsByUsingGender(gen);
	}
	public void selectStudentDetailsUsingGenderNameStreamDegreeEmailidAddress() {
		System.out.println("Enter Student Gender Or Name Or Student Or Degree Or EmailId Or Address");
		String enter=sc.next();
		studentDAO.seletStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrEmailidOrAddress(enter);
	}
	
	
	
}
