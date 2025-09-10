package com.employee1.employee1.serviceImpl;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee1.employee1.constants.ResponseCode;
import com.employee1.employee1.dtos.EmpReqByName;
import com.employee1.employee1.dtos.EmpRequestById;
import com.employee1.employee1.dtos.EmployeeRequestDto;
import com.employee1.employee1.dtos.ListOfResponse;
import com.employee1.employee1.dtos.ResponseDto;
import com.employee1.employee1.entities.Employee;
import com.employee1.employee1.repositoies.EmployeeRepository;
import com.employee1.employee1.services.EmployeeService;
import com.employee1.employee1.validation.EmployeeDataValidator;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
    private  EmployeeRepository employeeRepository;

	
	@Autowired
	private EmployeeDataValidator dataValidator;
	
    	
	long transactionId = Calendar.getInstance().getTimeInMillis();


    EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
	
	
	@Override
	public ListOfResponse createNewEmployeeData(EmployeeRequestDto requestDto) {
		
		ListOfResponse resp = new ListOfResponse();
		
		List<ResponseDto> errList = dataValidator.validateRequestData(requestDto);
		
		if (errList.isEmpty()) {
			
			String empName = "";
			String[] en =requestDto.getEmpName().split(" ") ;
			
			for (int i = 0; i < en.length; i++) {
				empName = empName+en[i].subSequence(0, 1);
			}
			
			String[] cName = requestDto.getCompanyName().split(" ");
			String cn = "";
			for (int i = 0; i < cName.length; i++) {
				cn = cn+cName[i].substring(0, 1);
			}
			
			String aadhar = requestDto.getAadharNumber();
			String ad = aadhar.substring(aadhar.length()-4);
			
			LocalDate date = LocalDate.now();
			int year = date.getYear();
			
			StringBuilder sb = new  StringBuilder();
			sb.append(cn)
			.append("/")
			.append(empName)
			.append("/")
			.append(year)
			.append("/")
			.append(ad);
			
			requestDto.setEmpId(sb.toString());
		
			Employee emp = employeeRepository.findByEmpId(sb.toString());
		
			if (emp == null) {
				
				Employee employee = mapToEntity(requestDto);
				employee.setCreatedTime(new Timestamp(Calendar.getInstance().getTimeInMillis()));
				employee.setStatus("T");
				employeeRepository.save(employee);
				resp.setStatus(ResponseCode.SVC001.getErrDesc());
				
				
			}else if (emp !=null && emp.getStatus().equals("T")) {
				
				resp.setStatus(ResponseCode.SVC098.getErrDesc());
			
			}else {
				
				updateData(emp, requestDto);
				
				resp.setStatus(ResponseCode.SVC030.getErrDesc());
			}
		
		
		} else {
			resp.setStatus(ResponseCode.SVC500.getErrDesc());
			resp.setResponse(errList);
		}
		
		
		return resp;
		
		
	}


	private void updateData(Employee emp, EmployeeRequestDto requestDto) {
		emp.setEmpId(requestDto.getEmpId());
		emp.setStatus("T");
		emp.setEmpName(requestDto.getEmpName());
		emp.setEmpEmail(requestDto.getEmpEmail());
		emp.setAddress(requestDto.getAddress());
		emp.setCaste(requestDto.getCaste());
		emp.setCompanyName(requestDto.getCompanyName());
		emp.setGender(requestDto.getGender());
		emp.setAadharNumber(requestDto.getAadharNumber());
		emp.setDateOfBirth(convertStringToDate(requestDto.getDateOfBirth()));
		emp.setJoiningDate(convertStringToDate(requestDto.getJoiningDate()));
		emp.setSalary(Double.parseDouble(requestDto.getSalary()));
		emp.setMobileNumber(requestDto.getMobileNumber()); 
		emp.setUpdatedTime(new Timestamp (Calendar.getInstance().getTimeInMillis()));
		employeeRepository.save(emp);
		
	}


	private Employee mapToEntity(EmployeeRequestDto requestDto) {
		Employee emp = new Employee();
		emp.setEmpId(requestDto.getEmpId());
		emp.setEmpName(requestDto.getEmpName());
		emp.setEmpEmail(requestDto.getEmpEmail());
		emp.setAddress(requestDto.getAddress());
		emp.setCaste(requestDto.getCaste());
		emp.setCompanyName(requestDto.getCompanyName());
		emp.setGender(requestDto.getGender());
		emp.setSalary(Double.parseDouble(requestDto.getSalary()));
		emp.setAadharNumber(requestDto.getAadharNumber());
		emp.setMobileNumber(requestDto.getMobileNumber());
		emp.setDateOfBirth(convertStringToDate(requestDto.getDateOfBirth()));
		emp.setJoiningDate(convertStringToDate(requestDto.getJoiningDate()));
		
		return emp;
		
	}


	private Date convertStringToDate(String dateOfBirth) {
		try {
			Date date = new SimpleDateFormat("yyyy-mm-dd").parse(dateOfBirth);
			return date;
		} catch (ParseException e) {
			
			e.printStackTrace();
		}
		
		return null;
		
	}


	@Override
	public List<Employee> geAllEmployee() {
		  List<Employee> allEmp = employeeRepository.findAll();
		  
		return allEmp;
	}


	@Override
	public Employee getEmpDataById(EmpRequestById reqById) {
		Employee empId = employeeRepository.findByEmpId(reqById.getEmpId());
		return empId;
	}


	@Override
	public Employee getEmpDataByName(EmpReqByName reqByName) {
		Employee empName = employeeRepository.findByEmpName(reqByName.getEmpName());
		return empName;
	}


	@Override
	public ListOfResponse updateEmployeeData(EmployeeRequestDto reqDto) {
		ListOfResponse resp = new ListOfResponse();
		Employee emp = employeeRepository.findByEmpId(reqDto.getEmpId());
		if (emp == null) {
			resp.setStatus(ResponseCode.SVC099.getErrDesc());
		}else {
			updateData(emp,reqDto);
			
			resp.setStatus(ResponseCode.SVC030.getErrDesc());
		}
		return resp;
	}




	
}
