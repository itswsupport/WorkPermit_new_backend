package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ehs.app.login.model.Department;


@Repository
public interface DeptRepository extends JpaRepository<Department, Long>
{

}
