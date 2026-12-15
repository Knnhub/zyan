package com.example.demo.daily.json;

import java.time.chrono.ThaiBuddhistDate;

public record DailyMilkQuantity(
		ThaiBuddhistDate start,
		ThaiBuddhistDate end,
		double morningKg,
		double eveningKg,
		double totalKg,
		double morningPercent,
		double eveningPercent,
		double diffMorningKg,
		double diffEveningKg,
		double diffTotalKg,
		Double diffPercent) {
}
