package com.ehs.app.login.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ehs.app.login.model.Role;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
	Role findByRole(@Param("roleName") String roleName);

//	Optional<Role> findByEmployeeCode(long emp_code);
}
