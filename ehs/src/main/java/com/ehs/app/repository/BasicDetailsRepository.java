package com.ehs.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.BasicDetailModel;

@Repository
public interface BasicDetailsRepository extends JpaRepository<BasicDetailModel, Long> {

	Optional<BasicDetailModel> findByBasicdetailsts(@Param("basicdetailsts")long basicdetailsts);


}
