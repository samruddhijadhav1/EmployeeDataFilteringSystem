package com.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="employees")
public class Employee {
	@Id
	private int emp_id;
	private String name;
	private String department;
	private double salary;
	
	
	public Employee() {
		
	}

	public Employee(int emp_id, String name, String department, double salary) {
		super();
		this.emp_id = emp_id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}


	public int getEmp_id() {
		return emp_id;
	}


	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDepartment() {
		return department;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", name=" + name + ", department=" + department + ", salary=" + salary
				+ "]";
	}
	
	

}
