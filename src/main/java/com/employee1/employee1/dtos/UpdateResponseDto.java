package com.employee1.employee1.dtos;

import com.employee1.employee1.entities.Employee;

public class UpdateResponseDto {

	
	private String status;
	private Employee emp;
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Employee getEmp() {
		return emp;
	}
	public void setEmp(Employee emp) {
		this.emp = emp;
	}
	
	
	
}
