package com.example.demo.daily.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ThaiBuddhistDate;
import java.time.temporal.ChronoUnit;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.daily.json.DailyMilkQuantity;
import com.example.demo.daily.repository.DailyMilkRepository;
import com.example.demo.daily.repository.PeriodAmount;

@Service
public class MilkDailyService {

	private static final ZoneId BANGKOK = ZoneId.of("Asia/Bangkok");

	private final DailyMilkRepository repo;

	public MilkDailyService(DailyMilkRepository repo) {
		this.repo = repo;
	}

	public DailyMilkQuantity daily(LocalDate date, LocalDate start, LocalDate end) {
		LocalDate from;
		LocalDate to;
		if (start == null && end == null) {
			LocalDate day = date != null ? date : LocalDate.now(BANGKOK);
			from = day;
			to = day;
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
		double morning = amount(repo.sumMorning(startOf(from), startOf(to.plusDays(1))));
		double evening = amount(repo.sumEvening(startOf(from), startOf(to.plusDays(1))));
		long days = ChronoUnit.DAYS.between(from, to) + 1;
		LocalDate previousEnd = from.minusDays(1);
		LocalDate previousStart = previousEnd.minusDays(days - 1);
		double previousMorning = amount(repo.sumMorning(startOf(previousStart), startOf(previousEnd.plusDays(1))));
		double previousEvening = amount(repo.sumEvening(startOf(previousStart), startOf(previousEnd.plusDays(1))));
		return split(from, to, morning, evening, previousMorning, previousEvening);
	}

	private static DailyMilkQuantity split(LocalDate from, LocalDate to, double morning, double evening,
			double previousMorning, double previousEvening) {
		double total = morning + evening;
		double previousTotal = previousMorning + previousEvening;
		Double diffPercent = previousTotal == 0d ? null : ((total - previousTotal) / previousTotal) * 100d;
		return new DailyMilkQuantity(ThaiBuddhistDate.from(from), ThaiBuddhistDate.from(to), morning, evening, total,
				share(morning, total), share(evening, total),
				morning - previousMorning, evening - previousEvening, total - previousTotal, diffPercent);
	}

	private static double amount(PeriodAmount total) {
		if (total == null || total.quantity() == null) {
			return 0d;
		}
		return total.quantity();
	}

	private static double share(double part, double total) {
		if (total == 0d) {
			return 0d;
		}
		return (part / total) * 100d;
	}

	private static LocalDateTime startOf(LocalDate day) {
		return day.atStartOfDay();
	}
}
