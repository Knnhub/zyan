package com.example.demo.memberTank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbc_mcc_member_tank")
public class TbcMccMemberTank {

	@Id
	@Column(name = "mcc_member_tank_id")
	private Integer tankId;

	@Column(name = "mcc_member_tank_number")
	private String tankNumber;

	@Column(name = "mcc_member_id")
	private Integer mccMemberId;

	public Integer getTankId() {
		return tankId;
	}

	public String getTankNumber() {
		return tankNumber;
	}

	public Integer getMccMemberId() {
		return mccMemberId;
	}
}
