package com.spring.employee.management.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.employee.management.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

@Repository("EmployeeDAOImpl")
public class EmployeeDaoimpl implements EmployeeDAO {
	private EntityManager entityManager;
	@Autowired
	public EmployeeDaoimpl(EntityManager theEntityManager) {
		entityManager=theEntityManager;
	}

	@Override
	public List<Employee> findAll() {
		Query query=entityManager.createQuery("from Employee");
		List<Employee> employees=query.getResultList();
		return employees;
	}

	@Override
	public Employee findById(int theId) {
		Employee theEmployee=entityManager.find(Employee.class,theId);
		return theEmployee;
	}

	@Override
	public void save(Employee theEmployee) {
		Employee dbEmployee=entityManager.merge(theEmployee);
		theEmployee.setId(dbEmployee.getId());
		
	}

	@Override
	public void deleteById(int theId) {
		Query query=entityManager.createQuery("delete from employee where id=employeeId");
		query.setParameter("employeeId", theId);
		query.executeUpdate();
		
	}

}
