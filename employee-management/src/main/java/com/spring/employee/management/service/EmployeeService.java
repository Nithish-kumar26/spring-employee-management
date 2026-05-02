package com.spring.employee.management.service;

import java.util.List;

import com.spring.employee.management.entity.Employee;

public interface EmployeeService {
	
	public List<Employee> findAll();
	
	public Employee findById(int theId);
	
	public void deleteById(int theId);
	
	public void save(Employee theEmployee);
	

}
