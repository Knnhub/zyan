package com.example.demo.cooperative.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_cooperative")
public class TbCooperative {

	@Id
	@Column(name = "coop_id")
	private Integer coopId;

	private String coopCode;

	private String coopName;

	private String coopProvince;

	private Integer status;

	public Integer getCoopId() {
		return coopId;
	}

	public String getCoopCode() {
		return coopCode;
	}

	public String getCoopName() {
		return coopName;
	}

	public String getCoopProvince() {
		return coopProvince;
	}

	public Integer getStatus() {
		return status;
	}
}
