package org.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class HODDetails {
@Id
 private int hodid;
 private String hodname;
 private String subject;
public HODDetails() {
	
}
public HODDetails(int hodid, String hodname, String subject) {
	super();
	this.hodid = hodid;
	this.hodname = hodname;
	this.subject = subject;
}
public int getHodid() {
	return hodid;
}
public void setHodid(int hodid) {
	this.hodid = hodid;
}
public String getHodname() {
	return hodname;
}
public void setHodname(String hodname) {
	this.hodname = hodname;
}
public String getSubject() {
	return subject;
}
public void setSubject(String subject) {
	this.subject = subject;
}
@Override
public String toString() {
	return "HODDetails [hodid=" + hodid + ", hodname=" + hodname + ", subject=" + subject + "]";
}
 
 
 
}
