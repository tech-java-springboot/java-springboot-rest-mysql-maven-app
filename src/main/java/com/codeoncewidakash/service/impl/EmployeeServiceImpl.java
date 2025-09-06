package com.codeoncewidakash.service.impl;

import org.springframework.stereotype.Service;

import com.codeoncewidakash.entity.Employee;
import com.codeoncewidakash.exception.EmployeeNotFoundException;
import com.codeoncewidakash.payload.EmployeeRequest;
import com.codeoncewidakash.payload.EmployeeResponse;
import com.codeoncewidakash.repo.EmployeeRepo;
import com.codeoncewidakash.service.IEmployeeService;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

	private EmployeeRepo employeeRepo;
	
	public EmployeeServiceImpl(EmployeeRepo employeeRepo) {
		this.employeeRepo = employeeRepo;
	}
	
	@Override
	public String registerEmployee(EmployeeRequest employeeRequest) {
		Employee employee = Employee.builder()
		.firstName(employeeRequest.firstName())
		.lastName(employeeRequest.lastName())
		.email(employeeRequest.email())
		.mobile(employeeRequest.mobile())
		.dept(employeeRequest.dept())
		.build();
		
		Employee registeredEmp = employeeRepo.save(employee);
		return "EMPLOYEE IS REGISTERED SUCCESSFULLY WITH ID: '"+registeredEmp.getId()+"'";
	}

	@Override
	public EmployeeResponse getEmployeeById(Long id) {
		Employee employee = employeeRepo.findById(id).orElseThrow(() -> new EmployeeNotFoundException("EMPLOYEE WITH ID '"+id+"' NOT FOUND!"));
		return new EmployeeResponse(employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail(), employee.getMobile(), employee.getDept());
	}

}
