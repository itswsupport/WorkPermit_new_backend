package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.WorkPermitAccess;

@Repository
public interface WorkPermitSettingRepository extends JpaRepository<WorkPermitAccess, Long> {

}
