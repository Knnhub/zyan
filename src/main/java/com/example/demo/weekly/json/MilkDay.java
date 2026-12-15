package com.example.demo.weekly.json;

import java.time.chrono.ThaiBuddhistDate;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MilkDay(
		ThaiBuddhistDate date,
		double morningKg,
		double eveningKg,
		double totalKg,
		@JsonProperty("isHighest") boolean isHighest,
		@JsonProperty("isToday") boolean isToday) {
}
