package com.codeoncewidakash.service;

import com.codeoncewidakash.payload.EmployeeRequest;
import com.codeoncewidakash.payload.EmployeeResponse;

public interface IEmployeeService {
	public String registerEmployee(EmployeeRequest employeeRequest);
	public EmployeeResponse getEmployeeById(Long id);
}
