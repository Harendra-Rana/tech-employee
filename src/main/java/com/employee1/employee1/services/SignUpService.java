package com.employee1.employee1.services;

import com.employee1.employee1.dtos.SignInRequestDto;
import com.employee1.employee1.dtos.SignInResponseDto;
import com.employee1.employee1.dtos.SignUpDto;

public interface SignUpService {

	String createSignUp(SignUpDto signUpDto);
	
	
	SignInResponseDto signIn(SignInRequestDto signinReqDto);


//	String generateToken(SignInRequestDto signinReqDto);


//	String verifyUser(SignInRequestDto signinReqDto);

}
