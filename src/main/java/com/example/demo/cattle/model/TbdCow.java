package com.example.demo.cattle.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbd_cow")
public class TbdCow {

	@Id
	@Column(name = "cow_id")
	private Integer cowId;

	@Column(name = "cow_type_id")
	private Integer cowTypeId;

	@Column(name = "cow_status")
	private Integer cowStatus;

	@Column(name = "farm_id")
	private Integer farmId;

	public Integer getCowId() {
		return cowId;
	}

	public Integer getCowTypeId() {
		return cowTypeId;
	}

	public Integer getCowStatus() {
		return cowStatus;
	}

	public Integer getFarmId() {
		return farmId;
	}
}
