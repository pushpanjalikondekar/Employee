package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Employee;

public interface EmployeeService {
	
	 void add(Employee emp);
	 List<Employee> display();
	 void delete(Integer id);
	 
}

