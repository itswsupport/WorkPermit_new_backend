package com.ehs.app.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.ehs.app.model.ContractorModel;

@Repository
public interface ContractorDetailsRepository extends JpaRepository<ContractorModel, Long> 
{

	Optional<ContractorModel> findTopByWorkPermitIdOrderByContractorIdDesc(@Param("id")long id);


}
