package com.ihis.admin.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.ihis.admin.entity.CaseWorker;

@Repository
@EnableJpaRepositories
public interface CaseWorkerRepository extends JpaRepository<CaseWorker, Integer> {

	boolean existsByemail(String email);

	boolean existsByphoneNo(Long phoneNo);

	@Query("SELECT cw FROM CaseWorker cw WHERE cw.active = 'Active'")
	List<CaseWorker> findByActive();

	
}
