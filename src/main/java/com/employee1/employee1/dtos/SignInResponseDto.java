package com.employee1.employee1.dtos;

import lombok.Data;

@Data
public class SignInResponseDto {

	  private String message;
	  
	  private boolean success;

	  public SignInResponseDto(String message, boolean success) {
		super();
		this.message = message;
		this.success = success;
	  }

	  public String getMessage() {
		  return message;
	  }

	  public void setMessage(String message) {
		  this.message = message;
	  }

	  public boolean isSuccess() {
		  return success;
	  }

	  public void setSuccess(boolean success) {
		  this.success = success;
	  }
	  
	  
}
