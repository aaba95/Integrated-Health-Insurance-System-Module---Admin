package com.ihis.admin.service;

import java.util.List;

import com.ihis.admin.DTO.PlanResponseDTO;
import com.ihis.admin.entity.Plan;

public interface PlanService {

	Plan savePlan(Plan plan);

	List<PlanResponseDTO> getAllPlans();


	Plan updatePlan(Plan plan);

	void softDeletePlan(int id);

	void deletePlan(int id);

}
