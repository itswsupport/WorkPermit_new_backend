package com.ehs.app.login.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.ehs.app.login.model.Plant;


public interface PlantRepository extends JpaRepository<Plant, Long> {

}
