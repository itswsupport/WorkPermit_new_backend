package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.AllHeadPlantMaster;
@Repository
public interface AllHeadPlantRepository extends JpaRepository<AllHeadPlantMaster, Long> {

	AllHeadPlantMaster findByPlantId(@Param("plantId")int plantId);

	boolean existsBySafetyOfficerCoo(@Param("safetyOfficerCoo") int safetyOfficerCoo);



}
