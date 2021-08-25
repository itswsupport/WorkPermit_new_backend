package com.ehs.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ehs.app.model.SettingModel;

public interface SettingRepository  extends JpaRepository<SettingModel, Long>
{

}
