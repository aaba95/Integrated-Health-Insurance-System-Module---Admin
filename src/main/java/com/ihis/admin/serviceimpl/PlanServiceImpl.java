package com.ihis.admin.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ihis.admin.DTO.PlanResponseDTO;
import com.ihis.admin.entity.Plan;
import com.ihis.admin.repo.PlanRepository;
import com.ihis.admin.service.PlanService;

@Service
public class PlanServiceImpl implements PlanService {

	
	@Autowired
	private PlanRepository planRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	
	
	@Override
	public Plan savePlan(Plan plan) {
	
		return planRepo.save(plan);
	}
	
	@Override
	public List<PlanResponseDTO> getAllPlans() {
		List<Plan> list_plan = planRepo.findAllActive();
		
		return list_plan.stream().map(plan -> modelMapper.map(plan, PlanResponseDTO.class)).collect(Collectors.toList());
	}
	
	@Override
	public Plan updatePlan(Plan plan) {
	
		return planRepo.save(plan);
	}
	
	
	@Override
	public void softDeletePlan(int id) {

		boolean flag = planRepo.existsById(id);
		
		Plan savedPlan = planRepo.findById(id).get();
		
		if(flag) {
			savedPlan.setActive("Deactive");
			
			planRepo.save(savedPlan);
		}	
	}
	
	@Override
	public void deletePlan(int id) {
	 planRepo.deleteById(id);
		
	}
}
