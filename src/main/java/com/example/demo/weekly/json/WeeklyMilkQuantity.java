package com.example.demo.weekly.json;

import java.time.chrono.ThaiBuddhistDate;
import java.util.List;

public record WeeklyMilkQuantity(ThaiBuddhistDate start, ThaiBuddhistDate end, List<MilkWeek> weeks) {
}
