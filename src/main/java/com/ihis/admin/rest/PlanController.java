package com.ihis.admin.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ihis.admin.DTO.PlanRequestDTO;
import com.ihis.admin.DTO.PlanResponseDTO;
import com.ihis.admin.resources.PlanResource;

@RestController
@RequestMapping(value = "/admin/plans")
public class PlanController {

	@Autowired
	private PlanResource planResource;

	@PostMapping
	public ResponseEntity<PlanResponseDTO> addPlan(@RequestBody PlanRequestDTO plan_Req_Dto) {

		PlanResponseDTO planResponseDTO = planResource.savePlan(plan_Req_Dto);
		return new ResponseEntity<PlanResponseDTO>(planResponseDTO, HttpStatus.CREATED);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<PlanResponseDTO> updatePlan(@RequestBody PlanRequestDTO plan_Req_Dto, @PathVariable int id) {
		PlanResponseDTO planResponseDTO = planResource.updatePlan(plan_Req_Dto, id);

		return new ResponseEntity<PlanResponseDTO>(planResponseDTO, HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<PlanResponseDTO>> getAllPlans(){
		
		List<PlanResponseDTO> planResponseDTO=planResource.getAllPlans();
		return new ResponseEntity<List<PlanResponseDTO>>(planResponseDTO,HttpStatus.OK);
		
	}
	
	@PatchMapping(value = "/{id}")
	public ResponseEntity<String> softDeletePlan(@PathVariable int id){
		
		planResource.softDeletePlan(id);
		
		return new ResponseEntity<String>("Plan Softly Deleted Successfully",HttpStatus.OK);
		
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<?> deletePlan(@PathVariable int id){
		
		planResource.deletePlan(id);
		
		return new ResponseEntity<>("Plan Deleted Permanently......", HttpStatus.OK);
		
	}
	
}
