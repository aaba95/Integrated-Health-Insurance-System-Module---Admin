package com.ihis.admin.DTO;

import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class CaseWorkerRequestDTO {

	@NotBlank(message = "Username is required")
	private String userName;
	
	@NotBlank(message = "Password is required")
    @Size(min = 4, message = "Password must be at least 8 characters")
	private String passWord;
	
	@NotBlank(message = "Name is required")
	private String name;
	
	@NotNull
	private Long phoneNo;
	
	private String address;
	
	private Integer pincode;

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	@NotNull
	private String email;
	
	//@Min(value = 21)
	private Integer age;
	
	 private String active;
	 
	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassWord() {
		return passWord;
	}

	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(Long phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getPincode() {
		return pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}
	
	
	
	
	
	
}
