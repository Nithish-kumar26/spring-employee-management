package com.spring.employee.management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.spring.employee.management.dao.EmployeeDAO;
import com.spring.employee.management.entity.Employee;

import jakarta.transaction.Transactional;
@Service
public class EmployeeServiceimpl implements EmployeeService{
	private EmployeeDAO employeeDAO;
	
	@Autowired
	public EmployeeServiceimpl
	(@Qualifier("employeeDAOImpl") EmployeeDAO theEmployeeDAO){
		
		employeeDAO=theEmployeeDAO;
	}

	@Override
	@Transactional
	public List<Employee> findAll() {
		return employeeDAO.findAll();
	}

	@Override
	@Transactional
	public Employee findById(int theId) {
		return employeeDAO.findById(theId);
		
	}

	@Override
	@Transactional
	public void deleteById(int theId) {
		employeeDAO.deleteById(theId);
		
	}

	@Override
	@Transactional
	public void save(Employee theEmployee) {
		employeeDAO.save(theEmployee);
	}

}
