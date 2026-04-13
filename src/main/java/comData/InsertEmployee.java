package comData;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateConfig;
import com.entity.Employee;

public class InsertEmployee {
	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();

		Employee e1 = new Employee();
        e1.setEmp_id(1);
        e1.setName("Amit");
        e1.setDepartment("IT");
        e1.setSalary(60000);

        Employee e2 = new Employee();
        e2.setEmp_id(2);
        e2.setName("Sneha");
        e2.setDepartment("HR");
        e2.setSalary(45000);

        Employee e3 = new Employee();
        e3.setEmp_id(3);
        e3.setName("Priya");
        e3.setDepartment("IT");
        e3.setSalary(70000);

        Employee e4 = new Employee();
        e4.setEmp_id(4);
        e4.setName("Rahul");
        e4.setDepartment("Finance");
        e4.setSalary(55000);

        Employee e5 = new Employee();
        e5.setEmp_id(5);
        e5.setName("Neha");
        e5.setDepartment("HR");
        e5.setSalary(40000);

        Employee e6 = new Employee();
        e6.setEmp_id(6);
        e6.setName("Karan");
        e6.setDepartment("IT");
        e6.setSalary(52000);

        Employee e7 = new Employee();
        e7.setEmp_id(7);
        e7.setName("Anjali");
        e7.setDepartment("Finance");
        e7.setSalary(48000);

        Employee e8 = new Employee();
        e8.setEmp_id(8);
        e8.setName("Rohit");
        e8.setDepartment("IT");
        e8.setSalary(65000);

        Employee e9 = new Employee();
        e9.setEmp_id(9);
        e9.setName("Pooja");
        e9.setDepartment("HR");
        e9.setSalary(42000);

        Employee e10 = new Employee();
        e10.setEmp_id(10);
        e10.setName("Vikas");
        e10.setDepartment("Finance");
        e10.setSalary(58000);

        session.save(e1);
        session.save(e2);
        session.save(e3);
        session.save(e4);
        session.save(e5);
        session.save(e6);
        session.save(e7);
        session.save(e8);
        session.save(e9);
        session.save(e10);

        tr.commit();
        session.close();

        System.out.println("10 Records Inserted Successfully ✅");
    }

}
