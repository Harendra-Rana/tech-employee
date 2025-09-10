package com.employee1.employee1.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.MediaType;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;

import com.employee1.employee1.dtos.EmpReqByName;
import com.employee1.employee1.dtos.EmpRequestById;
import com.employee1.employee1.dtos.EmployeeRequestDto;
import com.employee1.employee1.dtos.ListOfResponse;
import com.employee1.employee1.dtos.SignInRequestDto;
import com.employee1.employee1.entities.Employee;
import com.employee1.employee1.services.EmployeeService;

@RestController
@RequestMapping("/api/emp")
public class EmployeeController {

	@Autowired
	private EmployeeService empService;
	
	@PostMapping("/save")
	public ResponseEntity<ListOfResponse> createEmployeeData(@RequestBody EmployeeRequestDto requestDto){
		
		ListOfResponse savedEmp = null;
		
		if (requestDto == null) {
			return ResponseEntity.badRequest().build();
		}
		
		try {
				savedEmp = empService.createNewEmployeeData(requestDto);
			
		} catch (Exception e) {
			
		}
		
		 return new ResponseEntity<ListOfResponse>(savedEmp,HttpStatus.OK);
		
	 }
	
		@PostMapping("/getAll")
	  public ResponseEntity<List<Employee>> getAllEmployee(){
			
			
			 List<Employee> allEmployee = empService.geAllEmployee();
				
				return new ResponseEntity<List<Employee>>(allEmployee,HttpStatus.OK);
	  }
	
	
	
//	@PostMapping("/authenticate")
//	public ResponseEntity<?> getAllEmployee(@RequestBody SignInRequestDto signInRequest) {
//
//	    RestTemplate restTemplate = new RestTemplate();
//	    String signInUrl = "http://localhost:8080/api/auth/signIn";
//
//	    // Prepare request
//	    HttpHeaders headers = new HttpHeaders();
//	    headers.setContentType(MediaType.APPLICATION_JSON);
//	    HttpEntity<SignInRequestDto> entity = new HttpEntity<>(signInRequest, headers);
//
//	    // Step 1: Call signIn API
//	    ResponseEntity<String> loginResponse = restTemplate.postForEntity(signInUrl, entity, String.class);
//
//	    // Step 2: If login successful → fetch employees
//	    if (loginResponse.getStatusCode() == HttpStatus.OK &&
//	        loginResponse.getBody() != null &&
//	        loginResponse.getBody().toLowerCase().contains("successful")) {
//
//	        List<Employee> allEmployee = empService.geAllEmployee();
//	        return new ResponseEntity<>(allEmployee, HttpStatus.OK);
//	    }
//
//	    // Step 3: If login fails → return 401
//	    return new ResponseEntity<>("Invalid username or password", HttpStatus.UNAUTHORIZED);
//	}
//
	
	
//	@PostMapping("/authenticate")
//	public ResponseEntity<?> getAllEmployee(@RequestBody SignInRequestDto signInRequest) {
//	    try {
//	        RestTemplate restTemplate = new RestTemplate();
//	        String signInUrl = "http://localhost:8080/api/auth/signIn";
//
//	        // Prepare request for sign-in
//	        HttpHeaders headers = new HttpHeaders();
//	        headers.setContentType(MediaType.APPLICATION_JSON);
//	        HttpEntity<SignInRequestDto> requestEntity = new HttpEntity<>(signInRequest, headers);
//
//	        // Call sign-in API
//	        ResponseEntity<String> signInResponse = restTemplate.exchange(
//	            signInUrl,
//	            HttpMethod.POST,
//	            requestEntity,
//	            String.class
//	        );
//
//	        // If sign-in successful, fetch employees
//	        if (signInResponse.getStatusCode().is2xxSuccessful()) {
//	            List<Employee> allEmployee = empService.geAllEmployee();
//	            return ResponseEntity.ok(allEmployee);
//	        }
//	        else {
//	            return ResponseEntity.status(signInResponse.getStatusCode())
//	                .body(signInResponse.getBody());
//	        }
//	    } catch (RestClientException e) {
//	        // Handle API call exceptions
//	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//	            .body("Invalid username or password"+ e.getMessage());
//	    }
//	}
//	
		
	   @PostMapping("/get")		
	   public ResponseEntity<Employee> getEmpDataById(@RequestBody EmpRequestById reqById){
		
		   Employee empDataById = null;
		   
		   try {
			
			if (reqById != null) {
				 empDataById = empService.getEmpDataById(reqById);
			}
		} catch (Exception e) {
			
		}
		   
		   return new ResponseEntity<Employee>(empDataById,HttpStatus.OK);
		   
	   }
		
	   @PostMapping("/getByName")
	   public ResponseEntity<Employee> getEmpDataByName(@RequestBody EmpReqByName reqByName){
		 
		   Employee empDataByName = null;
		   
		   try {
			
			   if (reqByName != null) {
				
				    empDataByName = empService.getEmpDataByName(reqByName);
			}
		} catch (Exception e) {
			
		}
		   
		   return new ResponseEntity<Employee>(empDataByName,HttpStatus.OK);
		   
	   }
	   
	   @PostMapping("/update")
	   public ResponseEntity<ListOfResponse> updateEmployee(@RequestBody EmployeeRequestDto reqDto){
		   		
		   ListOfResponse updateEmployeeData=null;
		   try {
					
		   			if (reqDto != null) {
		   				
		   				 updateEmployeeData = empService.updateEmployeeData(reqDto);
					}
				} catch (Exception e) {
					
				}
		   
		   return new ResponseEntity<ListOfResponse>(updateEmployeeData, HttpStatus.OK);
		   
	   }
		
	
}
