
package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity // make normal class as jpa class-->given by jpa
@Table(name = "cts_emp_info") // if we want to give our table name(optional)
public class Employee {
	
	@Id // mandatory (primary key)
	@Column(name = "empno") // optional
	@Min(value = 1, message = "Employee id cannot be negative")
	@Getter
	@Setter
	private int empId;
	@NotBlank(message = "Name cannot be empty/blank/null")
	@Column(name = "ename", nullable = false, length = 10)
	@Size(min = 6, max = 145, message = "Name length must be (6,15)")
	private String empName;
	@Min(value = 10000, message = "Salary cannot be less than 1000")
	@Max(value = 100000, message = "Salary cannot be more than 100000")
	private int empSal;
	@NotEmpty(message = "Designation cannot null/empty")
	private String empDesg;

}