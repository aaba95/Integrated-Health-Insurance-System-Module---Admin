package com.ihis.admin.DTO;

import java.time.LocalDate;

public class PlanResponseDTO {

	private Integer id;
	
	private String planName;
	
	private String description;
	
	private LocalDate startDate;
	
	private LocalDate endDate;
	
	private Integer benefitAmt;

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

	public Integer getBenefitAmt() {
		return benefitAmt;
	}

	public void setBenefitAmt(Integer benefitAmt) {
		this.benefitAmt = benefitAmt;
	}
	
	
	
	
	
	
}
