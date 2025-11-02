package org.dao;

import java.sql.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.entity.StudentDetails;



public class StudentDAO {
  public void insertStudentDetails(StudentDetails stuDetails) {
	  /* 1)Load The Persistence.xml file*/
	  EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
	  /* 2)Establish the Connection */
	  /* 3)Create the platform */
	  EntityManager entityManger = entityManagerFactory.createEntityManager();
	  EntityTransaction transcation=entityManger.getTransaction();
	  /* 4)Begin the transaction */
	  transcation.begin();
	  /* 5)Perform the operation -> Insertion , Update, Deletion, Selection */
	 
    /* persist(object entity) is used to insert the object or save the object inside the table 
     * It is non static inbEntityManager interface 
     * It is argument method which takes entity class object as argument*/
	  entityManger.persist(stuDetails);
	  System.out.println("Data Inserted");
	  
     /* 6)Committing the transaction */
	  
	  transcation.commit();
	    
  }
  public void upadetEmalidByUsingStudentId(int id,String emailid) {
	  
	  EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
	  EntityManager entityManager =  entityManagerFactory.createEntityManager();
	  EntityTransaction transaction = entityManager.getTransaction();
	  transaction.begin();
	  
	  StudentDetails stuentDetails=entityManager.find(StudentDetails.class,id);
	  if(stuentDetails!=null) {
		  //Over riding email id in the object
		  stuentDetails.setStudentemailid(emailid);
		  //Mapping update operation in table
		  entityManager.merge(stuentDetails);
		  System.out.println("Student Emailid Updated");
		  
	  }
	  else {
		  System.err.println("No Data Found");
	  }
	  transaction.commit();
  }
  public void selectStudentDetailsByUsingStudentid(int id) {
	  EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
	  EntityManager entityManager =  entityManagerFactory.createEntityManager();
	  EntityTransaction transaction = entityManager.getTransaction();
	  transaction.begin();
	  
	  StudentDetails stuentDetails=entityManager.find(StudentDetails.class,id);
	  if(stuentDetails!=null) {
		  System.out.println(stuentDetails);
	  }
	  else {
		  System.err.println("No Data Found");
	  }
	  transaction.commit();
  }
  public void deleteStudentDetailsByUsingStudentId(int id) {
	  EntityManagerFactory entityManagerFactory  =Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
	  EntityManager entityManager =  entityManagerFactory.createEntityManager();
	  EntityTransaction transaction = entityManager.getTransaction();
	  transaction.begin();
	  
	  /* selection */
	  StudentDetails stuentDetails=entityManager.find(StudentDetails.class,id);
	  if(stuentDetails!=null) {
		  /* deletion */
		  entityManager.remove(stuentDetails);
		  System.out.println("Data Deleted");
	  }
	  else {
		  System.err.println("No Data Found");
	  }
	  transaction.commit();
  }
  public void updateStudentEmailidByUsingMobileNumber(String emailid,long mb)
	{
		//Update.
		String update="update StudentDetails student set student.studentemailid= '" +emailid+ "' where student.studentmobileno=" +mb;
		EntityManagerFactory entitymanagerfactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entitymanager=entitymanagerfactory.createEntityManager();
		EntityTransaction transaction=entitymanager.getTransaction();
		transaction.begin();
		
		Query query=entitymanager.createQuery(update);
		 int result=query.executeUpdate();
		 if(result!=0)
		 {
			 System.out.println("EmailID Updated");
		 }
		 else
		 {
			 System.out.println("No Data Found");
		 }
		 transaction.commit();
		 
		
	}
	public void deletestudentDetailsByUsingMobileNumber(long mb)
	{
		//delete.
				String delete="delete from StudentDetails student where student.studentmobileno=" +mb;
				EntityManagerFactory entitymanagerfactory=
						Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
				EntityManager entitymanager=entitymanagerfactory.createEntityManager();
				EntityTransaction transaction=entitymanager.getTransaction();
				transaction.begin();
				Query query=entitymanager.createQuery(delete);
				int result=query.executeUpdate();
				if(result!=0)
				{
					System.out.println("Details Deleted");
				}
				else
				{
					System.out.println("No Data Found");
				}
				transaction.commit();
		}
	public void upadteStudentPercentageByUsingStream(double percentage,String stream) {
		String upadte="update StudentDetails stu set stu.percentage=?1 where stu.stream=?2";
      /* position parameter->? index position of placeholder in the JPQL queries */
		EntityManagerFactory entitymanagerfactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entitymanager=entitymanagerfactory.createEntityManager();
		EntityTransaction transaction=entitymanager.getTransaction();
		transaction.begin();
		Query query=entitymanager.createQuery(upadte);
		/*set the values to the position parameter */
		query.setParameter(1, percentage);
		query.setParameter(2, stream);
		int res=query.executeUpdate();
		if(res!=0)
		{
			System.out.println("Perdentage Updated Successfully..");
		}
		else {
			System.out.println("No Data Found");
		}
		transaction.commit();
		
	}
	public void updateStudentPercentageByUsingStudentEmailId(double percentage,String emailid) {
		String update="update StudentDetails stu set stu.percentage=:per where stu.studentemailid=:email";
   /* named parameter-> : reference variable */
		EntityManagerFactory entitymanagerfactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entitymanager=entitymanagerfactory.createEntityManager();
		EntityTransaction transaction=entitymanager.getTransaction();
		transaction.begin();
		Query query=entitymanager.createQuery(update);
		query.setParameter("per", percentage);
		query.setParameter("email", emailid);
		int res=query.executeUpdate();
		if(res!=0)
		{
			System.out.println("Percentage Updated Successfully..!");
		}
		else {
			System.out.println("No Data Found");
		}
		transaction.commit();
	}
	public void deleteStudentDetaiilsByUsingGivenPercentage(double percentage) {
		String delete="delete from StudentDetails stu where stu.percentage<:per ";
		EntityManagerFactory entitymanagerfactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entitymanager=entitymanagerfactory.createEntityManager();
		EntityTransaction transaction=entitymanager.getTransaction();
		transaction.begin();
		Query query=entitymanager.createQuery(delete);
		query.setParameter("per", percentage);
		int res=query.executeUpdate();
		if(res>0) {
			System.out.println("Details Deleted");
		}
		else {
			System.out.println("No Data Found");
		}
		transaction.commit();
	}
	 public void selectStudentDetailsByUsingMobileNumber(long mb)
	 {
		 String selcet="select student from StudentDetails student where student.studentmobileno=?1";
		 EntityManagerFactory entitymanagerfactory=
					Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
			EntityManager entitymanager=entitymanagerfactory.createEntityManager();
			EntityTransaction transaction=entitymanager.getTransaction();
			transaction.begin();
			Query query=entitymanager.createQuery(selcet);
			query.setParameter(1, mb);
			try {
				/* It is used to execute the selection operations qurey which will get single object as a result gettinResult() is non  */

			StudentDetails studentdetails=(StudentDetails)query.getSingleResult();
			System.out.println("Student ID: "+studentdetails.getStudentid());
			System.out.println("Student Name: "+studentdetails.getStudentname());
			System.out.println("Student EmailId: "+studentdetails.getStudentemailid());
			System.out.println("Student Gender: "+studentdetails.getStudentgender());
			System.out.println("Student Password: "+studentdetails.getStudentpassword());
			System.out.println("Student MobileNo: "+studentdetails.getStudentmobileno());
			System.out.println("Student Percentage: "+studentdetails.getPercentage());
			System.out.println("Student Degree: "+studentdetails.getDegree());
			System.out.println("Student Address: "+studentdetails.getAddress());
			System.out.println("Student Stream: "+studentdetails.getStream());
			System.out.println("Student Age: "+studentdetails.getStudentage());
			}
			catch(Exception e) {
				System.out.println("No Data Found");
			}
	
	 }
	 public void selectStudentDetailsByUsingGender(String gender) {
		 String selcet="select stu from StudentDetails stu where stu.studentgender=:gender";
		 EntityManagerFactory entitymanagerfactory=
					Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
			EntityManager entitymanager=entitymanagerfactory.createEntityManager();
			EntityTransaction transaction=entitymanager.getTransaction();
			transaction.begin();
			Query query=entitymanager.createQuery(selcet);
			query.setParameter("gender", gender);
			List<StudentDetails>list=query.getResultList();
			if(!list.isEmpty()) {
				list.forEach((studentdetials)->{
					System.out.println("Student ID: "+studentdetials.getStudentid());
					System.out.println("Student Name: "+studentdetials.getStudentname());
					System.out.println("Student EmailId: "+studentdetials.getStudentemailid());
					System.out.println("Student Gender: "+studentdetials.getStudentgender());
					System.out.println("Student Password: "+studentdetials.getStudentpassword());
					System.out.println("Student MobileNo: "+studentdetials.getStudentmobileno());
					System.out.println("Student Percentage: "+studentdetials.getPercentage());
					System.out.println("Student Degree: "+studentdetials.getDegree());
					System.out.println("Student Address: "+studentdetials.getAddress());
					System.out.println("Student Stream: "+studentdetials.getStream());
					System.out.println("Student Age: "+studentdetials.getStudentage());
					
				});
			}
			else {
				System.out.println("No Data Found");
			}
	 }
  public void seletStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrEmailidOrAddress(String stuDetails) {
	  String select="select student from StudentDetails student where student.studentname=?1 "
	  		+ "or student.studentemailid=?2 or student.studentgender=?3 or student.stream=?4"
	  		+ " or student.degree=?5 or student.address=?6";
	  EntityManagerFactory entitymanagerfactory=
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		EntityManager entitymanager=entitymanagerfactory.createEntityManager();
		EntityTransaction transaction=entitymanager.getTransaction();
		transaction.begin();
		Query query=entitymanager.createQuery(select);
		query.setParameter(1, stuDetails);
		query.setParameter(2, stuDetails);
		query.setParameter(3, stuDetails);
		query.setParameter(4, stuDetails);
		query.setParameter(5, stuDetails);
		query.setParameter(6, stuDetails);
		List<StudentDetails>list=query.getResultList();
		if(!list.isEmpty()){
			list.forEach((studentdetials)->{
				System.out.println("Student ID: "+studentdetials.getStudentid());
				System.out.println("Student Name: "+studentdetials.getStudentname());
				System.out.println("Student EmailId: "+studentdetials.getStudentemailid());
				System.out.println("Student Gender: "+studentdetials.getStudentgender());
				System.out.println("Student Password: "+studentdetials.getStudentpassword());
				System.out.println("Student MobileNo: "+studentdetials.getStudentmobileno());
				System.out.println("Student Percentage: "+studentdetials.getPercentage());
				System.out.println("Student Degree: "+studentdetials.getDegree());
				System.out.println("Student Address: "+studentdetials.getAddress());
				System.out.println("Student Stream: "+studentdetials.getStream());
				System.out.println("Student Age: "+studentdetials.getStudentage());
				
			});
		}
		else {
			System.out.println("No Data Found");
		
             }
         }
  }