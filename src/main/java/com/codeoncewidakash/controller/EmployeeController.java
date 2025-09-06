package com.codeoncewidakash.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codeoncewidakash.payload.EmployeeRequest;
import com.codeoncewidakash.payload.EmployeeResponse;
import com.codeoncewidakash.service.IEmployeeService;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
	
	private IEmployeeService employeeService;
	
	public EmployeeController(IEmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> registerEmployee(@RequestBody EmployeeRequest employeeRequest){
		String response = employeeService.registerEmployee(employeeRequest);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping("/fetch/{id}")
	public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable(name = "id") Long empId){
		EmployeeResponse response = employeeService.getEmployeeById(empId);
		return ResponseEntity.ok(response);
	}
}
