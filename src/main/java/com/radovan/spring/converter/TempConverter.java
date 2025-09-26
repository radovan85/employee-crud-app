package com.radovan.spring.converter;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.radovan.spring.dto.EmployeeDto;
import com.radovan.spring.entity.EmployeeEntity;

//converts entity to dto and vice versa
@Component
public class TempConverter {

	private ModelMapper mapper; //requires bean

	@Autowired
	private void initialize(ModelMapper mapper) {
		this.mapper = mapper;
	}

	public EmployeeDto employeeEntityToDto(EmployeeEntity employeeEntity) {
		return mapper.map(employeeEntity, EmployeeDto.class);
	}

	public EmployeeEntity employeeDtoToEntity(EmployeeDto employeeDto) {
		return mapper.map(employeeDto, EmployeeEntity.class);
	}

}
