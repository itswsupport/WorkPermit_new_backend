package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.ContractorModel;

@Repository
public interface ContractorDetailsRepository extends JpaRepository<ContractorModel, Long> 
{

}
