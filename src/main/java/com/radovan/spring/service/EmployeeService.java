package com.radovan.spring.service;

import java.util.List;

import com.radovan.spring.dto.EmployeeDto;

public interface EmployeeService {

	EmployeeDto addEmployee(EmployeeDto employeeDto);

	EmployeeDto getEmployeeById(Integer employeeId);

	EmployeeDto updateEmployee(EmployeeDto employee, Integer employeeId);

	void deleteEmployee(Integer employeeId);

	List<EmployeeDto> listAll();
}
