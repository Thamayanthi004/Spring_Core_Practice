package org.apache.maven.archetypes.spring1;

public class Employee {
private int empId;
private String empName;
private double salary;
public Employee() {
    System.out.println("Default constructor called");
}
public Employee(int empId, String empName, double salary) {
	super();
	this.empId = empId;
	this.empName = empName;
	this.salary = salary;
}

// ✅ Correct setter (VERY IMPORTANT)
public void setId(int id) {
    this.empId = empId;
}

// ✅ Correct setter
public void setName(String name) {
    this.empName = empName;
}

// Optional getters (good practice)
public int getId() {
    return empId;
}

public String getName() {
    return empName;
}


public int getEmpId() {
	return empId;
}
public void setEmpId(int empId) {
	this.empId = empId;
}
public String getEmpName() {
	return empName;
}
public void setEmpName(String empName) {
	this.empName = empName;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
@Override
public String toString() {
	return "Employee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + "]";
}

}
