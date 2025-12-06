package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;


import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	private List<Employee>employees = new ArrayList<>();

	@Override
	public void add(Employee emp) {
		// TODO Auto-generated method stub
		employees.add(emp);

	}

	@Override
	public List<Employee> display() {
		// TODO Auto-generated method stub
		return employees;
	}
	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub
		for (Employee x : employees) {
			if(x.getId().intValue() == id.intValue()) {
				employees.remove(x);
				return;
			}
			
		}
		
	}

}
