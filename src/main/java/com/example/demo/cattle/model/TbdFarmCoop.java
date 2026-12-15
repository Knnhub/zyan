package com.example.demo.cattle.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbd_farm_coop")
public class TbdFarmCoop {

	@Id
	@Column(name = "farm_coop_id")
	private Integer farmCoopId;

	@Column(name = "farm_id")
	private Integer farmId;

	@Column(name = "coop_id")
	private Integer coopId;

	public Integer getFarmCoopId() {
		return farmCoopId;
	}

	public Integer getFarmId() {
		return farmId;
	}

	public Integer getCoopId() {
		return coopId;
	}
}
