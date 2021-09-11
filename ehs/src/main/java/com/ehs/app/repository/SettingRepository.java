package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ehs.app.model.SettingModel;
@Repository
public interface SettingRepository  extends JpaRepository<SettingModel, Long>
{

	void deleteByReportingId(long id);

}
