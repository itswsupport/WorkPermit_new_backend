package com.ehs.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.WorkPermitAction;

@Repository
public interface PlantHeadActionRepository extends JpaRepository<WorkPermitAction, Long> {


	List<WorkPermitAction> findByEhsActionAndEhsActionAuthoId(@Param("ehsAction")int ehs_action, @Param("ehsActionAuthoId")long ehs_action_autho);

	List<WorkPermitAction> findByEhsId(@Param("work_id")long work_id);


}
