package com.services;

import java.util.List;

import com.entity.Employee;
import com.repo.EmployeeRepo;

public class EmployeesServices {
	private EmployeeRepo repo=new EmployeeRepo();

	
	 public List<Employee> getEmployeeBySalary(double salary){
		   return repo.getEmployeeBySalary(salary);
	   }
	 
	 
	 public List<Object[]> getEmpNameAndSalary(){
		return repo.getEmpNameAndSalary();
		 
	 }
	 
	 public List<Employee> getEmployeeByDept(String dept) {
			return repo.getEmployeeByDepartment(dept);
		 }


		 public List<Employee> getEmployeeSortedBySalary() {
			return repo.getEmployeeSortedBySalary();
		 }
		 
	 

}
