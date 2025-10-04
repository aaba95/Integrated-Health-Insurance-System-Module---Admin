package com.ihis.admin.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ihis.admin.entity.Plan;

@Repository
public interface PlanRepository  extends JpaRepository<Plan, Integer>{

	@Query("SELECT pl FROM Plan pl WHERE pl.active = 'Active'")
	List<Plan> findAllActive();

}
