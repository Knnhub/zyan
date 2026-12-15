package com.example.demo.memberTank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbc_member")
public class TbcMember {

	@Id
	@Column(name = "member_id")
	private Integer memberId;

	@Column(name = "coop_id")
	private Integer coopId;

	public Integer getMemberId() {
		return memberId;
	}

	public Integer getCoopId() {
		return coopId;
	}
}
