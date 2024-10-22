package com.ehs.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import com.ehs.app.model.WorkPermitModel;

public interface WorkPermitRepository extends JpaRepository<WorkPermitModel, Long>
{


	List<WorkPermitModel> findByWorkPermitStatusOrderByIdDesc(@Param("workPermitStatus")int status);

	List<WorkPermitModel> findByRegBy(@Param("emp_code")long emp_code);



}
