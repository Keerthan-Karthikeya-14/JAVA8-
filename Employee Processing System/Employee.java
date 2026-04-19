package Employee Processing System;

public class Employee {
	 Integer id;
	 String name;
	 Integer salary;
	 Integer age;
	 String department;
	
	
	public Employee(Integer id,String name,Integer salary,Integer age,String department) {
		this.id=id;
		this.name=name;
		this.salary=salary;
		this.age=age;
		this.department=department;
	}
	
	
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id=id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary=salary;
	}
	
	public  Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age=age;
	}
	
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department=department;
	}
	
	public String toString() {
		return "The Employee ID is " +this.id+ "name of the employee "
	              +this.name+"salary of employee"+this.salary+"age is"+this.age;
	}
	

}
