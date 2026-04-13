package org.apache.maven.archetypes.example;

public class Student {
private int s_id;
private String sname;
private int marks;
public Student() {}
public Student(int s_id, String sname, int marks) {
	super();
	this.s_id = s_id;
	this.sname = sname;
	this.marks = marks;
}
public int getS_id() {
	return s_id;
}
public void setS_id(int s_id) {
	this.s_id = s_id;
}
public String getSname() {
	return sname;
}
public void setSname(String sname) {
	this.sname = sname;
}
public int getMarks() {
	return marks;
}
public void setMarks(int marks) {
	this.marks = marks;
}
@Override
public String toString() {
	return "Student [s_id=" + s_id + ", sname=" + sname + ", marks=" + marks + "]";
}

}
