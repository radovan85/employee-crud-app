package com.radovan.spring.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.radovan.spring.converter.TempConverter;
import com.radovan.spring.dto.EmployeeDto;
import com.radovan.spring.entity.EmployeeEntity;
import com.radovan.spring.exceptions.ExistingInstanceException;
import com.radovan.spring.exceptions.InstanceUndefinedException;
import com.radovan.spring.repository.EmployeeRepository;
import com.radovan.spring.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository employeeRepository;
	private TempConverter tempConverter;

	@Autowired
	private void initialize(EmployeeRepository employeeRepository, TempConverter tempConverter) {
		this.employeeRepository = employeeRepository;
		this.tempConverter = tempConverter;
	}

	@Override
	@Transactional
	public EmployeeDto addEmployee(EmployeeDto employeeDto) {
		// TODO Auto-generated method stub
		Optional<EmployeeEntity> employeeOptional = employeeRepository.findByEmail(employeeDto.getEmail());
		if (employeeOptional.isPresent()) {
			throw new ExistingInstanceException(new Error("This email exists already!"));
		}
		EmployeeEntity storedEmployee = employeeRepository.save(tempConverter.employeeDtoToEntity(employeeDto));
		return tempConverter.employeeEntityToDto(storedEmployee);
	}

	@Override
	@Transactional(readOnly = true)
	public EmployeeDto getEmployeeById(Integer employeeId) {
		// TODO Auto-generated method stub
		EmployeeEntity employeeEntity = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new InstanceUndefinedException(new Error("The employee has not been found!")));
		return tempConverter.employeeEntityToDto(employeeEntity);
	}

	@Override
	@Transactional
	public EmployeeDto updateEmployee(EmployeeDto employeeDto, Integer employeeId) {
		EmployeeDto currentEmployee = getEmployeeById(employeeId);
		Optional<EmployeeEntity> employeeOptional = employeeRepository.findByEmail(employeeDto.getEmail());
		if (employeeOptional.isPresent()) {
			EmployeeEntity foundEmployee = employeeOptional.get();
			if (foundEmployee.getEmployeeId() != currentEmployee.getEmployeeId()) {
				throw new ExistingInstanceException(new Error("This email exists already!"));
			}
		}
		employeeDto.setEmployeeId(currentEmployee.getEmployeeId());
		EmployeeEntity updatedEmployee = employeeRepository
				.saveAndFlush(tempConverter.employeeDtoToEntity(employeeDto));
		return tempConverter.employeeEntityToDto(updatedEmployee);
	}

	@Override
	@Transactional
	public void deleteEmployee(Integer employeeId) {
		getEmployeeById(employeeId);
		employeeRepository.deleteById(employeeId);
		employeeRepository.flush();
	}

	@Override
	@Transactional(readOnly = true)
	public List<EmployeeDto> listAll() {
		// TODO Auto-generated method stub
		return employeeRepository.findAll().stream().map(tempConverter::employeeEntityToDto)
				.collect(Collectors.toList());
	}

}
