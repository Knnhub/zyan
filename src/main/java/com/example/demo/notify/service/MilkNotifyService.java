package com.example.demo.notify.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.notify.json.MilkNotify;
import com.example.demo.notify.json.MilkNotifyPeriod;
import com.example.demo.notify.repository.MilkNotifyRepository;
import com.example.demo.notify.repository.MilkPeriodTotal;

@Service
public class MilkNotifyService {

	private static final ZoneId BANGKOK = ZoneId.of("Asia/Bangkok");

	private final MilkNotifyRepository repo;

	public MilkNotifyService(MilkNotifyRepository repo) {
		this.repo = repo;
	}

	public MilkNotify notify(LocalDate date, String period) {
		LocalDate day = date != null ? date : LocalDate.now(BANGKOK);
		List<String> periods = periods(period);
		LocalDateTime rangeStart = day.atStartOfDay();
		LocalDateTime rangeEndExclusive = day.plusDays(1).atStartOfDay();
		List<MilkNotifyPeriod> rows = new ArrayList<>();
		for (String name : periods) {
			MilkPeriodTotal total = "morning".equals(name)
					? repo.sumMorning(rangeStart, rangeEndExclusive)
					: repo.sumAfternoon(rangeStart, rangeEndExclusive);
			double quantity = total == null || total.quantity() == null ? 0d : total.quantity();
			long rowCount = total == null || total.rowCount() == null ? 0L : total.rowCount();
			rows.add(new MilkNotifyPeriod(name, day, quantity, rowCount));
		}
		return new MilkNotify(day, rows);
	}

	private static List<String> periods(String period) {
		if (period == null || period.isBlank()) {
			return List.of("morning", "afternoon");
		}
		String name = period.trim().toLowerCase();
		if ("morning".equals(name) || "afternoon".equals(name)) {
			return List.of(name);
		}
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "period must be morning or afternoon");
	}
}
