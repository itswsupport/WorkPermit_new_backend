package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ehs.app.model.WorkPermitAction;

public interface WorkActionRepository extends JpaRepository<WorkPermitAction , Long> {

}
