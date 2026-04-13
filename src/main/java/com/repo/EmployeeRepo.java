package com.repo;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;
import org.hibernate.query.Query;

import com.config.HibernateConfig;
import com.entity.Employee;
import com.services.EmployeesServices;

public class EmployeeRepo {
    SessionFactory sf = HibernateConfig.getSessionFactory();

	
	public List<Employee> getEmployeeBySalary(double salary) {

        List<Employee> emp = null;

        try {
            Session session = sf.openSession();

            Criteria criteria = session.createCriteria(Employee.class);

            criteria.add(Restrictions.gt("salary", salary));

            criteria.addOrder(Order.asc("salary"));

            emp = criteria.list();

            session.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return emp;
    }


	public List<Object[]> getEmpNameAndSalary() {
		List<Object[]> list =null;
		try {
			Session session = sf.openSession();
			Criteria criteria = session.createCriteria(Employee.class);
			criteria.setProjection(Projections.projectionList()
			.add(Projections.property("name"))
			.add(Projections.property("salary")));
			
			list = criteria.list();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		return list;
	}
	
	
	public List<Employee> getEmployeeByDepartment(String dept){
		List<Employee> emp = null;
		 
		 try {
			 Session session = sf.openSession();
			 
			 Criteria criteria = session.createCriteria(Employee.class);
			 SimpleExpression eq = Restrictions.eq("department", dept);
			criteria.add(eq);
			emp = criteria.list();
			 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		 
		 return emp;
	}
	public List<Employee> getEmployeeSortedBySalary() {
		List<Employee> emp = null;
		 
		 try {
			 Session session = sf.openSession();

		        Criteria criteria = session.createCriteria(Employee.class);

		        criteria.addOrder(Order.asc("salary"));

		        emp = criteria.list();

		        session.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		 
		 return emp;
	}

	
}
