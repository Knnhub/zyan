package com.example.demo.weekly.json;

import java.time.chrono.ThaiBuddhistDate;
import java.util.List;

public record MilkWeek(ThaiBuddhistDate weekStart, ThaiBuddhistDate weekEnd, double totalKg, double averageKg,
		List<MilkDay> days) {
}
