package comData;

import java.util.Arrays;
import java.util.List;

import com.entity.Employee;
import com.services.EmployeesServices;

public class DisplayNameAndSalary {
	public static void main(String[] args) {
		
		EmployeesServices service=new EmployeesServices();

		List<Object[]> list =service.getEmpNameAndSalary();
		for(Object[] row:list) {
			System.out.println(Arrays.toString(row));
		}
		
	}

}
