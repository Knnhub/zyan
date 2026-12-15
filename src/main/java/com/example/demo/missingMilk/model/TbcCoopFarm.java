package com.example.demo.missingMilk.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbc_coop_farm")
public class TbcCoopFarm {

	@Id
	@Column(name = "coop_farm_id")
	private Integer coopFarmId;

	@Column(name = "farm_id")
	private Integer farmId;

	@Column(name = "mccsub_member_id")
	private Integer memberId;

	public Integer getCoopFarmId() {
		return coopFarmId;
	}

	public Integer getFarmId() {
		return farmId;
	}

	public Integer getMemberId() {
		return memberId;
	}
}
