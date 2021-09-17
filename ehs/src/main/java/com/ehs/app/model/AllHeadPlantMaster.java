package com.ehs.app.model;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.ehs.app.login.model.Plant;



@Entity
@Table(name="allhead_plant_master")
public class AllHeadPlantMaster {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="all_head_id")
	private int id;
	
	@Column(name="plant_id")
	private int plant_Id;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "plant_id", referencedColumnName = "plant_id" ,insertable = false, updatable = false )
	Plant plantId; 
	
	@Column(name="plant_head_id")
	private int plantHeadId;

}
