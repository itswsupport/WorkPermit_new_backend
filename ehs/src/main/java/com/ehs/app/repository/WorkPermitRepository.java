package com.ehs.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.ehs.app.model.WorkPermitModel;

public interface WorkPermitRepository extends JpaRepository<WorkPermitModel, Long>
{

	Optional<WorkPermitModel> findByIdAndRegBy(@Param("id")long work_id,@Param("regBy") long emp_code);

	List<WorkPermitModel> findByWorkPermitStatus(@Param("workPermitStatus")int status);
	

}
