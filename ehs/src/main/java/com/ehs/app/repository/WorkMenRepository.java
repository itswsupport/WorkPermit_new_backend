package com.ehs.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.WorkMenModel;

@Repository
public interface WorkMenRepository extends JpaRepository<WorkMenModel, Long>
{

	List<WorkMenModel> findByWorkPermitIDOrderByIdAsc(@Param("workPermitId") long workPermitId);


}
