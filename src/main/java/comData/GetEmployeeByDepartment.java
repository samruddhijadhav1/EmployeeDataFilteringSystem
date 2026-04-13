package comData;

import java.util.List;
import java.util.Scanner;

import javax.transaction.Transaction;

import org.hibernate.Session;

import com.config.HibernateConfig;
import com.entity.Employee;
import com.services.EmployeesServices;


public class GetEmployeeByDepartment {
	
	public static void main(String[] args) {
		EmployeesServices service=new EmployeesServices();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Department....");
		String dept = sc.next();
		List<Employee> emp = service.getEmployeeByDept(dept);	
		
		System.out.println(emp);

	}
}
