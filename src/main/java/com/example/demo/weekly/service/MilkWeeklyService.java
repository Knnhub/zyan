package com.example.demo.weekly.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.chrono.ThaiBuddhistDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.weekly.json.MilkDay;
import com.example.demo.weekly.json.MilkWeek;
import com.example.demo.weekly.json.WeeklyMilkQuantity;
import com.example.demo.weekly.repository.DayAmount;
import com.example.demo.weekly.repository.WeeklyMilkRepository;

@Service
public class MilkWeeklyService {

	private static final ZoneId BANGKOK = ZoneId.of("Asia/Bangkok");

	private final WeeklyMilkRepository repo;

	public MilkWeeklyService(WeeklyMilkRepository repo) {
		this.repo = repo;
	}

	public WeeklyMilkQuantity weekly(LocalDate start, LocalDate end) {
		LocalDate from;
		LocalDate to;
		if (start == null && end == null) {
			LocalDate today = LocalDate.now(BANGKOK);
			from = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
			to = from.plusDays(6);
		} else if (start == null) {
			from = end;
			to = end;
		} else if (end == null) {
			from = start;
			to = start;
		} else {
			from = start;
			to = end;
		}
		if (to.isBefore(from)) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "end is before start");
		}
		LocalDate today = LocalDate.now(BANGKOK);
		Map<LocalDate, Double> morningByDay = amounts(repo.sumMorningByDay(from.atStartOfDay(), to.plusDays(1).atStartOfDay()));
		Map<LocalDate, Double> eveningByDay = amounts(repo.sumEveningByDay(from.atStartOfDay(), to.plusDays(1).atStartOfDay()));
		List<MilkWeek> weeks = new ArrayList<>();
		LocalDate weekStart = from.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
		LocalDate lastWeek = to.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
		while (!weekStart.isAfter(lastWeek)) {
			LocalDate weekEnd = weekStart.plusDays(6);
			LocalDate dayFrom = weekStart.isBefore(from) ? from : weekStart;
			LocalDate dayTo = weekEnd.isAfter(to) ? to : weekEnd;
			weeks.add(week(weekStart, weekEnd, dayFrom, dayTo, morningByDay, eveningByDay, today));
			weekStart = weekStart.plusWeeks(1);
		}
		return new WeeklyMilkQuantity(ThaiBuddhistDate.from(from), ThaiBuddhistDate.from(to), weeks);
	}

	private static MilkWeek week(LocalDate weekStart, LocalDate weekEnd, LocalDate dayFrom, LocalDate dayTo,
			Map<LocalDate, Double> morningByDay, Map<LocalDate, Double> eveningByDay, LocalDate today) {
		List<LocalDate> dates = new ArrayList<>();
		double highest = Double.NEGATIVE_INFINITY;
		for (LocalDate day = dayFrom; !day.isAfter(dayTo); day = day.plusDays(1)) {
			dates.add(day);
			highest = Math.max(highest, morningByDay.getOrDefault(day, 0d) + eveningByDay.getOrDefault(day, 0d));
		}
		boolean highestMarked = false;
		double sum = 0d;
		List<MilkDay> days = new ArrayList<>();
		for (LocalDate day : dates) {
			double morning = morningByDay.getOrDefault(day, 0d);
			double evening = eveningByDay.getOrDefault(day, 0d);
			double total = morning + evening;
			boolean isHighest = !highestMarked && total == highest;
			if (isHighest) {
				highestMarked = true;
			}
			sum += total;
			days.add(new MilkDay(ThaiBuddhistDate.from(day), morning, evening, total, isHighest, day.equals(today)));
		}
		double average = dates.isEmpty() ? 0d : sum / dates.size();
		return new MilkWeek(ThaiBuddhistDate.from(weekStart), ThaiBuddhistDate.from(weekEnd), sum, average, days);
	}

	private static Map<LocalDate, Double> amounts(List<DayAmount> rows) {
		Map<LocalDate, Double> byDay = new HashMap<>();
		for (DayAmount row : rows) {
			if (row.day() == null) {
				continue;
			}
			byDay.put(row.day(), row.quantity() == null ? 0d : row.quantity());
		}
		return byDay;
	}
}
