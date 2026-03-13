package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	EmployeeRepository repository;

	@Override
	public String saveEmployee(Employee employee) {
		
		repository.save(employee);
		return "Employee Saved successfully";
	}

	@Override
	public String updateEmployee(Employee employee) {
		
		repository.save(employee);
		return "Employee Update successfully";

	}

	@Override
	public String deleteEmployee(int empId) {
		
		repository.deleteById(empId);
		return "Employee Deleted";
	}

	@Override
	public Employee getEmployee(int empId) {
		
		Optional<Employee> optional=repository.findById(empId);
		return optional.get();
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return repository.findAll();
	}

	@Override
	public List<Employee> getEmployeesByDesg(String empDesg) {
		
		return repository.getEmployeesByDesg(empDesg);
	}

	@Override
	public List<Employee> getEmployeesBetweenSal(int initialSal, int finalSal) {
		
		return repository.getEmployeesBetweenSal(initialSal, finalSal);
	}

}
