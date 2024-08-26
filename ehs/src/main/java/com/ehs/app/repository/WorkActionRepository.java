package com.ehs.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.ehs.app.model.WorkPermitAction;

public interface WorkActionRepository extends JpaRepository<WorkPermitAction , Long> {


	Optional<WorkPermitAction> findByEhsIdAndEhsAction(@Param("ehsId")long ehsId, @Param("ehsAction")int ehsAction);

	Optional<WorkPermitAction> findByEhsId(long workPermitId);

}
