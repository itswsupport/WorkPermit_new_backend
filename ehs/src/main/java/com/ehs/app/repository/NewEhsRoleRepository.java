package com.ehs.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ehs.app.model.NewEhsRole;

public interface NewEhsRoleRepository extends JpaRepository<NewEhsRole, Long> {

	List<NewEhsRole> findByStatusOrderByIdAsc(int status);

	List<NewEhsRole> findAllByOrderByIdAsc();

	/** Role Master list: everything except Deleted (-1). */
	List<NewEhsRole> findByStatusNotOrderByIdAsc(int status);

	Optional<NewEhsRole> findTopByOrderByIdDesc();

	boolean existsByRoleIgnoreCase(String role);

	/** Same name on a different role: the edited role itself does not count. */
	boolean existsByRoleIgnoreCaseAndIdNot(String role, Long id);

	/** An Active role (status 1) with this name, other than the given one. */
	Optional<NewEhsRole> findFirstByRoleIgnoreCaseAndStatusAndIdNot(String role, int status, Long id);
}
