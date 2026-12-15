package com.example.demo.memberTank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbc_mcc_member")
public class TbcMccMember {

	@Id
	@Column(name = "mcc_member_id")
	private Integer mccMemberId;

	@Column(name = "mcc_member_name")
	private String memberName;

	@Column(name = "member_id")
	private Integer accountId;

	public Integer getMccMemberId() {
		return mccMemberId;
	}

	public String getMemberName() {
		return memberName;
	}

	public Integer getAccountId() {
		return accountId;
	}
}
