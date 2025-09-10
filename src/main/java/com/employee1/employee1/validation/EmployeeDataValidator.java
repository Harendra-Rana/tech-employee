package com.employee1.employee1.validation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.employee1.employee1.constants.ResponseCode;
import com.employee1.employee1.dtos.EmployeeRequestDto;
import com.employee1.employee1.dtos.ResponseDto;

@Component
public class EmployeeDataValidator {

	
		public List<ResponseDto> validateRequestData(EmployeeRequestDto requestDto) {
		
		List<ResponseDto> resp = new ArrayList<>();
		
		
		if (requestDto.getEmpName() == null || requestDto.getEmpName().isEmpty() || "".equals(requestDto.getEmpName())) {
			resp.add(responseSet(ResponseCode.SVC002, requestDto));
		}else if (requestDto.getEmpName() != null && ! "".equals(requestDto.getEmpName()
				.trim()) && !requestDto.getEmpName().trim().matches("^[A-Za-z ]+$") ) {
			resp.add(responseSet(ResponseCode.SVC003, requestDto));
		}
		
		
		if (requestDto.getEmpEmail() == null || requestDto.getEmpEmail().isEmpty() || "".equals(requestDto.getEmpEmail())) {
			resp.add(responseSet(ResponseCode.SVC004, requestDto));
		}else if (!requestDto.getEmpEmail().trim() 
				.matches("^\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\\b$") ) {
			resp.add(responseSet(ResponseCode.SVC005, requestDto));
		}
		
		
		if (requestDto.getMobileNumber() == null || requestDto.getMobileNumber().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC007, requestDto));
		}else if (!requestDto.getMobileNumber().matches("(9|8|7|6)[0-9]{9}$")) {
			resp.add(responseSet(ResponseCode.SVC008, requestDto));
		}
		
		
		if (requestDto.getAadharNumber() == null || requestDto.getAadharNumber().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC010, requestDto));
		}else if (!requestDto.getAadharNumber().matches("^[0-9]{12}$")) {
			resp.add(responseSet(ResponseCode.SVC011, requestDto));
		}
		
		
		if (requestDto.getSalary() == null || requestDto.getSalary().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC013, requestDto));
		}else if (!requestDto.getSalary().matches("[0-9]+\\.*[0-9]*")) {
			resp.add(responseSet(ResponseCode.SVC014, requestDto));
		}
		
		
		if (requestDto.getDateOfBirth() == null || requestDto.getDateOfBirth().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC015, requestDto));
		}else if (!requestDto.getDateOfBirth().matches("^(19|20)\\d\\d-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$")) {
			resp.add(responseSet(ResponseCode.SVC016, requestDto));
		}
		
		
		if (requestDto.getJoiningDate() == null || requestDto.getJoiningDate().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC017, requestDto));
		}else if (!requestDto.getJoiningDate().matches("^(19|20)\\d\\d-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$")) {
			resp.add(responseSet(ResponseCode.SVC018, requestDto));
		}
		
		
		if (requestDto.getGender() == null || requestDto.getGender().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC019, requestDto));
		}else if (!requestDto.getGender().matches("^[F|M]$")) {
			resp.add(responseSet(ResponseCode.SVC020, requestDto));
		}
		
		
		if (requestDto.getCaste() == null || requestDto.getCaste().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC024, requestDto));
		}else if (!requestDto.getCaste().equalsIgnoreCase("GEN") && !requestDto.getCaste().equalsIgnoreCase("OBC")
				&& !requestDto.getCaste().equalsIgnoreCase("SC") && !requestDto.getCaste().equalsIgnoreCase("ST")) {
			resp.add(responseSet(ResponseCode.SVC025, requestDto));
		}
		
		
		if (requestDto.getAddress() == null || requestDto.getAddress().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC021, requestDto));
		}else if (!requestDto.getAddress().matches("^[A-Za-z0-9 , ]+$")) {
			resp.add(responseSet(ResponseCode.SVC022, requestDto));
		}
		
		
		if (requestDto.getCompanyName() == null || requestDto.getCompanyName().isEmpty()) {
			resp.add(responseSet(ResponseCode.SVC023, requestDto));
			
		}
		return resp;
		
		
	}
	
	private ResponseDto responseSet(ResponseCode code , EmployeeRequestDto req) {
		ResponseDto resdto = new ResponseDto();
		resdto.setFieldName(code.getFieldName());
		resdto.setErrorCode(code.getErrorCode());
		resdto.setErrMsg(code.getErrDesc());
		return resdto;
		
	}

	
	
}

