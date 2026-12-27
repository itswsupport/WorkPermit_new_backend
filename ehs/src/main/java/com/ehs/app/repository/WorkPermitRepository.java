package com.ehs.app.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.ehs.app.model.WorkPermitModel;

public interface WorkPermitRepository extends JpaRepository<WorkPermitModel, Long>
{


	List<WorkPermitModel> findByWorkPermitStatusOrderByIdDesc(@Param("workPermitStatus")int status);

	List<WorkPermitModel> findByRegBy(@Param("emp_code")long emp_code);

	List<WorkPermitModel> findByWorkPermitStatusAndPlantIdOrderByIdDesc(@Param("status") int status,@Param("plantId") int plantId);

	
	@Query(value = "SELECT ehs_work_permit_id FROM ehs_work_permit_mst " +
            "WHERE plant_id = :plantId " +
            "AND work_permit_status = :status " +
            "AND STR_TO_DATE(start_date, '%Y-%m-%d') >= NOW() - INTERVAL 20 DAY " +
            "ORDER BY ehs_work_permit_id  DESC", nativeQuery = true)
List<Number> findIdsByWorkPermitStatusAndPlantIdAndRecentStartDate(
     @Param("status") int status,
     @Param("plantId") int plantId);





}
