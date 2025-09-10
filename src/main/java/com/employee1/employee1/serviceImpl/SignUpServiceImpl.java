package com.employee1.employee1.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.employee1.employee1.dtos.SignInRequestDto;
import com.employee1.employee1.dtos.SignInResponseDto;
import com.employee1.employee1.dtos.SignUpDto;
import com.employee1.employee1.entities.SignUp;
import com.employee1.employee1.repositoies.SignUpRepository;
import com.employee1.employee1.security.JWTService;
import com.employee1.employee1.services.SignUpService;

@Service
public class SignUpServiceImpl implements SignUpService{

	@Autowired
	private SignUpRepository signUpRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JWTService jwtService;


	@Override
	public String createSignUp(SignUpDto signUpDto) {
	
		if (signUpRepository.existsByEmail(signUpDto.getEmail())) {
			
			return "Email already exists";
		}
		
		 SignUp signUp = new SignUp();
		 signUp.setName(signUpDto.getName());
		 signUp.setEmail(signUpDto.getEmail());
		 signUp.setAddress(signUpDto.getAddress());
		 signUp.setMobile(signUpDto.getMobile());
		 signUp.setPassword(passwordEncoder.encode(signUpDto.getPassword()));
		 signUp.setUsername(signUpDto.getUsername());
		 
		
		 signUpRepository.save(signUp);
		 return "Signup successful";
	}


	@Override
	public SignInResponseDto signIn(SignInRequestDto signinReqDto) {
		Optional<SignUp> userOpt = signUpRepository.findByEmail(signinReqDto.getEmail());
		
		
		if (userOpt.isEmpty()) {
			
			return new SignInResponseDto("User not found" ,false);
		}
		
			SignUp user = userOpt.get();
			
			if (passwordEncoder.matches(signinReqDto.getPassword(), user.getPassword())) {
	            
				return new SignInResponseDto("Signin successful", true);
	        
			} else {
	            
				return new SignInResponseDto("Invalid password", false);
	        }
			


		
	}


	

//	@Override
//	public String verifyUser(SignInRequestDto signinReqDto) {
//		Authentication authenticate = 
//				authManager.authenticate(new UsernamePasswordAuthenticationToken(signinReqDto.getEmail(), signinReqDto.getPassword()));
//		
//		if (authenticate.isAuthenticated()) {
//			return jwtService.generateToken(signinReqDto.getEmail());
//		} 
//		return "Fail";
//	}
}
