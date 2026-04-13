package comData;

import java.util.List;

import com.entity.Employee;
import com.services.EmployeesServices;

public class SortedBySalary {
	public static void main(String[] args) {
		EmployeesServices service=new EmployeesServices();
		
	
		List<Employee> emp = service.getEmployeeSortedBySalary();	
		
		System.out.println(emp);

	}
}
