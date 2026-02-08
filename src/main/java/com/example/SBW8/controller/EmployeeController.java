package com.example.SBW8.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SBW8.entity.Employee;
import com.example.SBW8.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/employees")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public String getEmployees() {
		return "List of Amplifier's Employees";
	}

	@GetMapping("/home")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public String getEmployeesHome() {
		return "Home API";
	}

	@GetMapping("/employees/all")
	@PreAuthorize("hasRole('Admin')")
	public List<Employee> getAllEmployees() {
		return employeeService.getAllEmployees();
	}
	
}
