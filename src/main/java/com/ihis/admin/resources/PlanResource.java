package com.ihis.admin.resources;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ihis.admin.DTO.PlanRequestDTO;
import com.ihis.admin.DTO.PlanResponseDTO;
import com.ihis.admin.entity.Plan;
import com.ihis.admin.service.PlanService;

@Component
public class PlanResource {

	@Autowired
	private PlanService planService;

	@Autowired
	private ModelMapper modelMapper;

	public PlanResponseDTO savePlan(PlanRequestDTO plan_Req_Dto) {

		Plan plan = modelMapper.map(plan_Req_Dto, Plan.class);
		plan.setActive("Active");

		Plan savedPlan = planService.savePlan(plan);

		PlanResponseDTO planResponseDTO = modelMapper.map(savedPlan, PlanResponseDTO.class);

		return planResponseDTO;
	}

	public PlanResponseDTO updatePlan(PlanRequestDTO plan_Req_Dto, int id) {

		Plan plan = modelMapper.map(plan_Req_Dto, Plan.class);

		plan.setId(id);
		
		plan.setActive("Active");

		Plan savedPlan = planService.updatePlan(plan);

		PlanResponseDTO planResponseDTO = modelMapper.map(savedPlan, PlanResponseDTO.class);

		return planResponseDTO;
	}

	public List<PlanResponseDTO> getAllPlans() {

		List<PlanResponseDTO> list_plan=planService.getAllPlans();
		
		return list_plan;
	}

	public void softDeletePlan(int id) {
		
		planService.softDeletePlan(id);
		
	}

	public void deletePlan(int id) {
		
		planService.deletePlan(id);
		
	}

}
