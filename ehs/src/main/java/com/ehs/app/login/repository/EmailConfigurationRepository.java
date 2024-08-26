package com.ehs.app.login.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ehs.app.login.model.EmailConfiguration;

@Repository
public interface EmailConfigurationRepository extends JpaRepository<EmailConfiguration, Long>{


}
