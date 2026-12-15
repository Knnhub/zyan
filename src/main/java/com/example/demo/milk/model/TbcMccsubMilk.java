package com.example.demo.milk.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbc_mccsub_milk")
public class TbcMccsubMilk {

	@Id
	@Column(name = "mccsub_milk_id")
	private Integer milkId;

	@Column(name = "mccsub_member_id")
	private Integer memberId;

	@Column(name = "mccsub_milk_m_amount")
	private Double morningAmount;

	@Column(name = "mccsub_milk_m_date")
	private LocalDateTime morningDate;

	@Column(name = "mccsub_milk_e_amount")
	private Double eveningAmount;

	@Column(name = "mccsub_milk_e_date")
	private LocalDateTime eveningDate;

	public Integer getMilkId() {
		return milkId;
	}

	public Integer getMemberId() {
		return memberId;
	}

	public Double getMorningAmount() {
		return morningAmount;
	}

	public LocalDateTime getMorningDate() {
		return morningDate;
	}

	public Double getEveningAmount() {
		return eveningAmount;
	}

	public LocalDateTime getEveningDate() {
		return eveningDate;
	}
}
