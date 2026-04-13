package org.apache.maven.archetypes.example;

public class College {
private int c_id;
private String cName;
private Student s1;
public College() {}
public College(int c_id, String cName, Student s1) {
	super();
	this.c_id = c_id;
	this.cName = cName;
	this.s1 = s1;
}
public int getC_id() {
	return c_id;
}
public void setC_id(int c_id) {
	this.c_id = c_id;
}
public String getcName() {
	return cName;
}
public void setcName(String cName) {
	this.cName = cName;
}
public Student getS1() {
	return s1;
}
public void setS1(Student s1) {
	this.s1 = s1;
}
@Override
public String toString() {
	return "College [c_id=" + c_id + ", cName=" + cName + ", s1=" + s1 + "]";
}
public void setStudent(Student student) {
    this.s1 = student;
}
}
