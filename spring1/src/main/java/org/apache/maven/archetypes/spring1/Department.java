package org.apache.maven.archetypes.spring1;
public class Department {
	int deptId;
	String name;
	
	Employee empobj;
	
	
	
	public Department(int deptId, String name, Employee empobj) {
		super();
		this.deptId = deptId;
		this.name = name;
		this.empobj = empobj;
	}
	public Department() {
		
	}
	
	
	public Employee getEmpobj() {
		return empobj;
	}
	public void setEmpobj(Employee empobj) {
		this.empobj = empobj;
	}
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", name=" + name + ", empobj=" + empobj + "]";
	}
	
	
	
	

}