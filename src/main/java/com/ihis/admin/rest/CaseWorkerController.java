package com.ihis.admin.rest;

import java.util.List;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

import com.ihis.admin.DTO.CaseWorkerRequestDTO;
import com.ihis.admin.DTO.CaseWorkerResponseDTO;
import com.ihis.admin.resources.CaseWorkerResource;

@RestController
@RequestMapping(value = "/admin/caseworkers")
public class CaseWorkerController {

	Logger log = LoggerFactory.getLogger(CaseWorkerController.class);

	@Autowired
	private CaseWorkerResource cw_resource;

	@PostMapping
	public ResponseEntity<CaseWorkerResponseDTO> addCaseWorker(
			@Valid @RequestBody CaseWorkerRequestDTO caseworker_req_dto) {

	
			CaseWorkerResponseDTO cwResponseDto = cw_resource.saveCaseWorker(caseworker_req_dto);
			return new ResponseEntity<CaseWorkerResponseDTO>(cwResponseDto, HttpStatus.CREATED);
		
		
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<CaseWorkerResponseDTO> updateCaseWorker(@RequestBody CaseWorkerRequestDTO caseworker_req_dto,
			@PathVariable int id) {
		CaseWorkerResponseDTO cwResponseDto = cw_resource.updateCaseWorker(caseworker_req_dto, id);
		return new ResponseEntity<CaseWorkerResponseDTO>(cwResponseDto, HttpStatus.OK);
	}

	@GetMapping
	public ResponseEntity<List<CaseWorkerResponseDTO>> getAllCaseWorker() {
		List<CaseWorkerResponseDTO> listCwResponseDto = cw_resource.getAllCaseWorker();

		return new ResponseEntity<List<CaseWorkerResponseDTO>>(listCwResponseDto, HttpStatus.OK);
	}

	@PatchMapping(value = "/{id}")
	public ResponseEntity<String> softDeleteCaseWorker(@PathVariable int id) {

		cw_resource.softDeleteCaseWorker(id);

		return new ResponseEntity<String>("CaseWorker Softly Deleted Successfully", HttpStatus.OK);
	}

	@DeleteMapping(value = "/{id}")
	public ResponseEntity<String> deleteCaseWorker(@PathVariable int id) {
		cw_resource.deleteCaseWorker(id);

		return new ResponseEntity<String>("CaseWorker Deleted Permanently", HttpStatus.OK);
	}

}
