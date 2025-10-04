package com.ihis.admin.serviceimpl;

import java.util.List;

import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ihis.admin.DTO.CaseWorkerResponseDTO;
import com.ihis.admin.entity.CaseWorker;
import com.ihis.admin.globalexception.CaseWorkerAlreadyExistException;
import com.ihis.admin.repo.CaseWorkerRepository;
import com.ihis.admin.service.CaseWorkerService;

@Service
public class CaseWorkerServiceImpl implements CaseWorkerService {

	
	@Autowired
	private CaseWorkerRepository case_worker_repo;

	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public CaseWorker saveCaseWorker(CaseWorker caseWorker) {
		boolean flag1=case_worker_repo.existsByemail(caseWorker.getEmail());
		boolean flag2=case_worker_repo.existsByphoneNo(caseWorker.getPhoneNo());
		if(flag1!=flag2) {
			CaseWorkerAlreadyExistException e=new  CaseWorkerAlreadyExistException("CaseWorker Already Exists By given Email ID OR Phone Number");
			throw e;
		}
		return case_worker_repo.save(caseWorker);
	}
	
	@Override
	public CaseWorker updateCaseWorker(CaseWorker updateCaseWorker) {
		
		return case_worker_repo.save(updateCaseWorker);
	}
	
	@Override
	public List<CaseWorkerResponseDTO> getAllCaseWorker() {
	
		List<CaseWorker> list_cw = case_worker_repo.findByActive();
		
	
		 return list_cw.stream()
	                .map(worker -> modelMapper.map(worker, CaseWorkerResponseDTO.class))
	                .collect(Collectors.toList());
		
	}
	
	@Override
	public void softDeleteCaseWorker(int id) {
		
		boolean flag = case_worker_repo.existsById(id);
		
		CaseWorker savedCaseWorker = case_worker_repo.findById(id).get();
		
		if(flag) {
			
			savedCaseWorker.setActive("Deactive");
			case_worker_repo.save(savedCaseWorker);
		}
		
	}
	
	@Override
	public void deleteCaseWorker(int id) {
		case_worker_repo.deleteById(id);
		
	}
	
}
