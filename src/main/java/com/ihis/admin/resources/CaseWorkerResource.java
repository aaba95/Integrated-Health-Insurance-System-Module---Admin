package com.ihis.admin.resources;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ihis.admin.DTO.CaseWorkerRequestDTO;
import com.ihis.admin.DTO.CaseWorkerResponseDTO;
import com.ihis.admin.entity.CaseWorker;
import com.ihis.admin.service.CaseWorkerService;

@Component
public class CaseWorkerResource {

	@Autowired
	private CaseWorkerService cw_worker_service;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public CaseWorkerResponseDTO saveCaseWorker(CaseWorkerRequestDTO caseworker_req_dto) {
	
		
		CaseWorker caseWorker = modelMapper.map(caseworker_req_dto, CaseWorker.class);
		
		caseWorker.setActive("Active");
		
		CaseWorker savedCaseWorker=cw_worker_service.saveCaseWorker(caseWorker);
		
		
		CaseWorkerResponseDTO caseWorkerResponseDTO = modelMapper.map(savedCaseWorker, CaseWorkerResponseDTO.class);
		return caseWorkerResponseDTO;
	}

	public CaseWorkerResponseDTO updateCaseWorker(CaseWorkerRequestDTO caseworker_req_dto, int id) {

		CaseWorker UpdateCaseWorker = modelMapper.map(caseworker_req_dto, CaseWorker.class);
		
		UpdateCaseWorker.setId(id);
		
		UpdateCaseWorker.setActive("Active");
		
		CaseWorker updateCaseWorker = cw_worker_service.updateCaseWorker(UpdateCaseWorker);
		
		CaseWorkerResponseDTO caseWorkerResponseDTO = modelMapper.map(updateCaseWorker, CaseWorkerResponseDTO.class);
		
		return caseWorkerResponseDTO;
	}

	public List<CaseWorkerResponseDTO> getAllCaseWorker() {
		
		List<CaseWorkerResponseDTO> list_cw=cw_worker_service.getAllCaseWorker();
		
		//CaseWorkerResponseDTO list_cwResponseDto =  modelMapper.map(list_cw, CaseWorkerResponseDTO.class);
		
		return list_cw;
	}

	public void softDeleteCaseWorker(int id) {
	
		cw_worker_service.softDeleteCaseWorker(id);
		
		
		
	}

	public void deleteCaseWorker(int id) {
		cw_worker_service.deleteCaseWorker(id);
		
	}

}
