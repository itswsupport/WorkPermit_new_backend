package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.WorkMenModel;

@Repository
public interface WorkMenRepository extends JpaRepository<WorkMenModel, Long>
{

}
