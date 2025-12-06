package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;



@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService es;
	
	@GetMapping("/")
	public String home() {
		return new String("Hello World!!");
	}
	
	
	@PostMapping("add") 
	public void add(@RequestBody Employee emp) {
		//TODO: process POST request
		
		es.add(emp);
	}
	
	@GetMapping("display")
	public List<Employee>display(){
		return es.display();
	}
	
	@DeleteMapping("delete={id}")
	public void delete(@PathVariable Integer id) {
		es.delete(id);
		
	}
	

}
