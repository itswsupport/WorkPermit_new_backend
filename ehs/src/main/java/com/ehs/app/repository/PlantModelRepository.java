package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ehs.app.login.model.Plant;


@Repository
public interface PlantModelRepository extends JpaRepository<Plant, Long>
{
	
}
