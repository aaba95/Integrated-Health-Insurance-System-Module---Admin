package com.ihis.admin.entity;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "PLAN_DTLS")
public class Plan {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "plan_seq")
	@SequenceGenerator(name = "plan_seq", sequenceName = "plandtls_seq", initialValue = 1001, allocationSize = 1)
	@Column(name = "PL_ID")
	private Integer id;
	
	@Column(name = "PL_NAME")
	private String planName;
	
	@Column(name = "PL_DESCRIPTION")
	private String description;
	
	@Column(name = "PL_STARTDATE")
	private LocalDate startDate;
	
	@Column(name = "PL_ENDDATE")
	private LocalDate endDate;
	
	@Column(name = "PL_BENEFIT_AMT")
	private Integer benefitAmt;
	
	@Column(name = "PL_ACTIVE")
	private String active;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public Integer getBenefitAmt() {
		return benefitAmt;
	}

	public void setBenefitAmt(Integer benefitAmt) {
		this.benefitAmt = benefitAmt;
	}


	
	
}
