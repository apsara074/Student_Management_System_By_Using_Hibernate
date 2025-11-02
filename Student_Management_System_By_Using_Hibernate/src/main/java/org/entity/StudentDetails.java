package org.entity;
//monolithic
import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name="Student_Details")
public class StudentDetails {
	@Id
	@Column(name="Stu_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int studentid;
	@Column(name="Stu_Name",nullable=false)
    private String studentname;
	@Column(name="Stu_Age",nullable=false)
    private int studentage;
	@Column(name="Stu_EmailId",nullable=false,unique=true)
    private String studentemailid;
	@Column(name="Stu_Gender",nullable=false)
    private String studentgender;
	@Column(name="Stu_Password",nullable=false)
    private String studentpassword;
	@Column(name="Stu_MobileNo",nullable=false,unique=true)
    private long studentmobileno;
	@Column(name="Stu_YearOfPass",nullable=false)
    private Date yop;
	@Column(name="Stu_DateOfBirth",nullable=false)
    private Date dob;
	@Column(name="Stu_Stream",nullable=false)
    private String stream;
	@Column(name="Stu_Degree",nullable=false)
    private String degree;
	@Column(name="Stu_Percentage",nullable=false)
    private double percentage;
	@Column(name="Stu_Address",nullable=false)
    private String address;
    
	public StudentDetails() {
		
	}

	public StudentDetails(int studentid, String studentname, int studentage, String studentemailid,
			String studentgender, String studentpassword, long studentmobileno, Date yop, Date dob, String stream,
			String degree, double percentage, String address) {
		super();
		this.studentid = studentid;
		this.studentname = studentname;
		this.studentage = studentage;
		this.studentemailid = studentemailid;
		this.studentgender = studentgender;
		this.studentpassword = studentpassword;
		this.studentmobileno = studentmobileno;
		this.yop = yop;
		this.dob = dob;
		this.stream = stream;
		this.degree = degree;
		this.percentage = percentage;
		this.address = address;
	}

	public int getStudentid() {
		return studentid;
	}

	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}

	public String getStudentname() {
		return studentname;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}

	public int getStudentage() {
		return studentage;
	}

	public void setStudentage(int studentage) {
		this.studentage = studentage;
	}

	public String getStudentemailid() {
		return studentemailid;
	}

	public void setStudentemailid(String studentemailid) {
		this.studentemailid = studentemailid;
	}

	public String getStudentgender() {
		return studentgender;
	}

	public void setStudentgender(String studentgender) {
		this.studentgender = studentgender;
	}

	public String getStudentpassword() {
		return studentpassword;
	}

	public void setStudentpassword(String studentpassword) {
		this.studentpassword = studentpassword;
	}

	public long getStudentmobileno() {
		return studentmobileno;
	}

	public void setStudentmobileno(long studentmobileno) {
		this.studentmobileno = studentmobileno;
	}

	public Date getYop() {
		return yop;
	}

	public void setYop(Date yop) {
		this.yop = yop;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getStream() {
		return stream;
	}

	public void setStream(String stream) {
		this.stream = stream;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "StudentDetails [studentid=" + studentid + ", studentname=" + studentname + ", studentage=" + studentage
				+ ", studentemailid=" + studentemailid + ", studentgender=" + studentgender + ", studentpassword="
				+ studentpassword + ", studentmobileno=" + studentmobileno + ", yop=" + yop + ", dob=" + dob
				+ ", stream=" + stream + ", degree=" + degree + ", percentage=" + percentage + ", address=" + address
				+ "]";
	}

	
    
    
    
    
}
