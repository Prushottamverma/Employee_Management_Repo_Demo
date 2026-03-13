package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {//http://localhost:1234/employees
	
	@Autowired
	EmployeeService service;
	@GetMapping("/message")//http://localhost:1234/employees
	@ResponseBody
	public String getMessage() {
		return "Leave us we are getting sleep";
	}
	
	@PostMapping("/save")//http://localhost:8990/employees/save
	public String createEmployee(@RequestBody Employee employee) {
		return service.saveEmployee(employee);
	}
	@PutMapping("/update")
	public String updateEmployee(@RequestBody Employee employee) {
		return service.updateEmployee(employee);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable("id") int empId) {
		return service.deleteEmployee(empId);
	}
	
	@GetMapping("/fetch/{id}")
	public Employee getEmployee(@PathVariable("id") int empId) {
		return service.getEmployee(empId);
	}
	
	@GetMapping("/fetchAll") // http://localhost:1234/employees/fetchAll
	public List<Employee> getAllEmployees() {
		return service.getAllEmployees();
	}
 
	@GetMapping("/fetchAllByDesg/{empDesg}") // http://localhost:1234/employees/fetchAll
	public List<Employee> getEmployeesByDesg(@PathVariable("empDesg") String empDesg) {
		return service.getEmployeesByDesg(empDesg);
	}
 
	@GetMapping("/fetchAllBetween") // http://localhost:1234/employees/fetchAll
	public List<Employee> saveEmployeesBetweenSal(@RequestParam("sal1") int initialSal,
			@RequestParam("sal2") int finalSal) {
		return service.getEmployeesBetweenSal(initialSal, finalSal);
	}
	
	
	
	

}
