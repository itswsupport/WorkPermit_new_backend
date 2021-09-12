package com.ehs.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ehs.app.model.WorkPermitModel;

public interface WorkPermitRepository extends JpaRepository<WorkPermitModel, Long>
{


}
