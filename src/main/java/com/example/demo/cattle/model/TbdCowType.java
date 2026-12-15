package com.example.demo.cattle.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbd_cow_type")
public class TbdCowType {

	@Id
	@Column(name = "cow_type_id")
	private Integer cowTypeId;

	@Column(name = "cow_type_code")
	private String cowTypeCode;

	@Column(name = "cow_type_name")
	private String cowTypeName;

	public Integer getCowTypeId() {
		return cowTypeId;
	}

	public String getCowTypeCode() {
		return cowTypeCode;
	}

	public String getCowTypeName() {
		return cowTypeName;
	}
}
