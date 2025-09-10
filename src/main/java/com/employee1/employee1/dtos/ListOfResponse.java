package com.employee1.employee1.dtos;

import java.util.List;

import lombok.Data;

@Data
public class ListOfResponse {

	private String status;
	
	private List<ResponseDto> response;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<ResponseDto> getResponse() {
		return response;
	}

	public void setResponse(List<ResponseDto> response) {
		this.response = response;
	}
	
	

}
