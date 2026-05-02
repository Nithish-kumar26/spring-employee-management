package com.spring.employee.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.employee.management.entity.Employee;
import com.spring.employee.management.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	private EmployeeService employeeservice;
	
	@Autowired
	public EmployeeController(EmployeeService theEmployeeService)
	{
		employeeservice=theEmployeeService;
	}
	@GetMapping("/employees")
	public List<Employee> findAll(){
		return employeeservice.findAll();
		
	}
	@GetMapping("/employees/{employeeId}")
	public Employee getEmployee(@PathVariable int employeeId) {
		Employee theEmployee=employeeservice.findById(employeeId);
		if(theEmployee==null) {
			throw new RuntimeException("EmployeeId not found" +employeeId);
		}
		return theEmployee;
		
	}
	@PostMapping("/employees")
	public Employee addEmployee(@RequestBody Employee theEmployee) {
		theEmployee.setId(0);
		employeeservice.save(theEmployee);
		return theEmployee;
		
	}@PutMapping("/emplyees")
	public Employee updateEmployee(@RequestBody Employee theEmployee) {
		employeeservice.save(theEmployee);
		return theEmployee;
		
	}
	@DeleteMapping("/employees/{employeeId}")
	public String deleteEmployee(@PathVariable int employeeId) {
		Employee tempEmployee=employeeservice.findById(employeeId);
		 if(tempEmployee==null) {
			 throw new RuntimeException("EmployeeID not found");
		 }
		 return "Emloyee deleted";
	}
}
