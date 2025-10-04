package com.ihis.admin.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "CASE_WORKER_DTLS")
public class CaseWorker {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "caseworker_seq")
	@SequenceGenerator(name = "caseworker_seq", sequenceName = "caseworkerdtls_seq", initialValue = 2501, allocationSize = 1)
	@Column(name = "CW_ID")
	private Integer id;

	@Column(name = "CW_USERNAME")
	private String userName;

	@Column(name = "CW_PASSWORD")
	private String passWord;

	@Column(name = "CW_NAME")
	private String name;

	@Column(name = "CW_PHONENO")
	private Long phoneNo;

	@Column(name = "CW_EMAIL")
	private String email;
	
	@Column(name = "CW_AGE")
	private Integer age;
	
	@Column(name = "CW_ADDRESS")
	private String address;

	@Column(name = "CW_PINCODE")
	private Integer pincode;

	@Column(name = "CW_ACTIVE")
	private String active;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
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
