package com.ehs.app.login.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ehs.app.login.model.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmployeeCode(@Param("employeeCode") long username);

	    @Query(value="select u from emp_details_mst u  where u.roles in :roles", nativeQuery=true)
	    public List<User> findByRoles(@Param("roles") List<String> roles);

	    @Query(value="select * from emp_details_mst  where dept_id IN (:deptIds)", nativeQuery=true)
		List<User> findAllByDeptIdIn(@Param("deptIds") List<Long> deptIds);

		@Query(value="select e.emp_fname,e.emp_lname,e.emp_mname from emp_details_mst e where e.emp_code = :emp_code", nativeQuery=true)
	    Object findEmpNameByEmployeeCode(@Param("emp_code") long emp_code);

		@Query(value="select emp_details_mst.plant_id from emp_details_mst where emp_details_mst.emp_code = :emp_code", nativeQuery=true)
	    Optional<User> findEmpPlantByEmployeeCode(@Param("emp_code") long emp_code);
}
