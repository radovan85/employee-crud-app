package com.radovan.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.radovan.spring.dto.EmployeeDto;
import com.radovan.spring.exceptions.DataNotValidatedException;
import com.radovan.spring.service.EmployeeService;

@RestController
@RequestMapping(value = "/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping
	public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
		return new ResponseEntity<>(employeeService.listAll(), HttpStatus.OK);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<EmployeeDto> getEmployeeDetails(@PathVariable("id") Integer employeeId) {
		return new ResponseEntity<>(employeeService.getEmployeeById(employeeId), HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<String> createEmployee(@RequestBody @Validated EmployeeDto employeeDto, Errors errors) {

		if (errors.hasErrors()) {
			throw new DataNotValidatedException(new Error("Employee data has not been validated!"));
		}

		EmployeeDto storedEmployee = employeeService.addEmployee(employeeDto);
		return new ResponseEntity<String>("Employee with id " + storedEmployee.getEmployeeId() + " has been stored!",
				HttpStatus.CREATED);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<String> updateEmployee(@RequestBody @Validated EmployeeDto employeeDto,
			@PathVariable("id") Integer employeeId, Errors errors) {

		if (errors.hasErrors()) {
			throw new DataNotValidatedException(new Error("Employee data has not been validated!"));
		}

		EmployeeDto updatedEmployee = employeeService.updateEmployee(employeeDto, employeeId);
		return new ResponseEntity<String>(
				"The emplioyee with id " + updatedEmployee.getEmployeeId() + " has been updated!", HttpStatus.OK);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") Integer employeeId) {
		employeeService.deleteEmployee(employeeId);
		return new ResponseEntity<String>("Employee with id " + employeeId + " has been removed!", HttpStatus.OK);
	}

}
