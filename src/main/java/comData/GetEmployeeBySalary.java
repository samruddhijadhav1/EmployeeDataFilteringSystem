package comData;

import java.util.List;

import com.entity.Employee;

import com.services.EmployeesServices;

public class GetEmployeeBySalary {
	
public static void main(String[] args) {
		
		EmployeesServices service=new EmployeesServices();
		List<Employee> allEmpSalary =service.getEmployeeBySalary(50000);
	    
	     for(Employee employees :allEmpSalary) {
	    	 System.out.println(employees);
	     }


}
}


