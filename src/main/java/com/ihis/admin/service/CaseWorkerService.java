package com.ihis.admin.service;

import java.util.List;

import com.ihis.admin.DTO.CaseWorkerResponseDTO;
import com.ihis.admin.entity.CaseWorker;

public interface CaseWorkerService {

	CaseWorker saveCaseWorker(CaseWorker caseWorker);

	List<CaseWorkerResponseDTO> getAllCaseWorker();

	CaseWorker updateCaseWorker(CaseWorker updateCaseWorker);

	

	void softDeleteCaseWorker(int id);

	void deleteCaseWorker(int id);

	

}
