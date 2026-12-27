package com.ehs.app.login.repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ehs.app.login.model.Plant;


public interface PlantRepository extends JpaRepository<Plant, Long> {

	/** One query; findAll() runs another for the heads of every plant. */
	@Query("select p from Plant p left join fetch p.allHeadPlantMaster order by p.plantId")
	List<Plant> findAllWithHeads();

	Optional<Plant> findByPlantCode(@Param("plant_code") String plant_code);

}
