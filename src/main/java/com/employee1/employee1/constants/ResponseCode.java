package com.employee1.employee1.constants;

public enum ResponseCode {

	SVC001(""             , "SVC001" , "SUCCESS"),
	SVC002("empName"      , "SVC002" ,  "Employee Name must not be null or Empty"),
	SVC003("empName"      , "SVC003" ,  "Invalid Employee Name"),
	SVC004("empEmail"     , "SVC004" ,  "Employee Email must not be null or Empty"),
	SVC005("empEmail"     , "SVC005" ,  "Invalid Employee Email"),
	SVC006("empEmail"     , "SVC006" ,  "This email id is already present in DB"),
	SVC007("mobileNumber" , "SVC007" ,  "Mobile Number must not be null or Empty"),
	SVC008("mobileNumber" , "SVC008" ,  "Mobile Number should be in the Indian Format"),
	SVC009("mobileNumber" , "SVC009" ,  "This mobile number is already in use"),
	SVC010("aadharNumber" , "SVC010" ,  "Employee Aadhar must not be null or Empty"),
	SVC011("aadharNumber" , "SVC011" ,  "Aadhar shold be of 12 digits only"),
	SVC012("aadharNumber" , "SVC012" ,  "Aadhar Number is already in use"),
	SVC013("salary"       , "SVC013" ,  "Employee salary must not be null"),
	SVC014("salary"       , "SVC014" ,  "Employee Salary must be in Decimal format"),
	SVC015("dateOfBirth"  , "SVC015" ,  "Employee DOB must not be null"),
	SVC016("dateOfBirth"  , "SVC016" ,  "please enter the DOB into valid format(yyyy-mm-dd)"),
	SVC017("joingDate"    , "SVC017" ,  "Employee joing Date must not be null"),
	SVC018("joingDate"    , "SVC018" ,  "please enter DOJ into valid format(yyyy-mm-dd"),
	SVC019("gender"       , "SVC019" ,  "Employee Gender must not be null or Empty"),
	SVC020("gender"       , "SVC020" ,  "Invalid Gender"),
	SVC021("address"      , "SVC021" ,  "Employee Address must not be null or Empty"),
	SVC022("address"      , "SVC022" ,  "Invalid Address"),
	SVC023("companyName"  , "SVC023" ,  "Company Name must not be null or Empty"),
	SVC024("caste"        , "SVC024" ,  "Employee caste must not be null or Empty"),
	SVC025("caste"        , "SVC025" ,  "Please provide valid caste"),
	SVC030(""             , "SVC030" ,  "Record Updated Successfully !!"),
	SVC035(""             , "SVC035" ,  "Invalid Status"),
	SVC098(""             , "SVC098" ,  "User is already exist"),
	SVC099(""             , "SVC099" ,  "Given EmpId is not present in db"),
	SCV100(""             , "SVC100" ,  "Invalid Payload, Please check the same"),
	SVC200(""             , "SVC200" ,  "OK"),
	SVC300(""             , "SVC300" ,  "Fail"),
	SVC400(""             , "SVC400" ,  "Unexpected Error"),
	SVC500(""             , ""       ,  "FAILED !!"),
	SVC600(""             , ""       ,  "PARITAL !!");
	
	
	
	

	private String fieldName;
	private String errorCode;
	private String errDesc;
	
	
	public String getFieldName() {
		return fieldName;
	}
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrDesc() {
		return errDesc;
	}
	public void setErrDesc(String errDesc) {
		this.errDesc = errDesc;
	}
	
	
	
	private ResponseCode(String fieldName, String errorCode, String errDesc) {
		this.fieldName = fieldName;
		this.errorCode = errorCode;
		this.errDesc = errDesc;
	
	}
	
}
