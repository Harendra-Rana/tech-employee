package com.employee1.employee1.services;

import java.util.List;

import com.employee1.employee1.dtos.EmpReqByName;
import com.employee1.employee1.dtos.EmpRequestById;
import com.employee1.employee1.dtos.EmployeeRequestDto;
import com.employee1.employee1.dtos.ListOfResponse;
import com.employee1.employee1.entities.Employee;

public interface EmployeeService {

	ListOfResponse createNewEmployeeData(EmployeeRequestDto requestDto);

	List<Employee> geAllEmployee();

	Employee getEmpDataById(EmpRequestById reqById);

	Employee getEmpDataByName(EmpReqByName reqByName);

	ListOfResponse  updateEmployeeData(EmployeeRequestDto reqDto);

	
}
