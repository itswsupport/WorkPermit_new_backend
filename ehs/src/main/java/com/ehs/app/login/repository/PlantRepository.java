package com.ehs.app.login.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.ehs.app.login.model.Plant;


public interface PlantRepository extends JpaRepository<Plant, Long> {

	Optional<Plant> findByPlantCode(@Param("plant_code") String plant_code);

}
