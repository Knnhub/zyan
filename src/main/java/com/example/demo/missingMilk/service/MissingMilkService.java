package com.example.demo.missingMilk.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.missingMilk.json.MissingCoop;
import com.example.demo.missingMilk.json.MissingMilkAlert;
import com.example.demo.missingMilk.repository.MissingMilkRepository;

@Service
public class MissingMilkService {

	private static final ZoneId BANGKOK = ZoneId.of("Asia/Bangkok");

	private final MissingMilkRepository repo;

	public MissingMilkService(MissingMilkRepository repo) {
		this.repo = repo;
	}

	public MissingMilkAlert missing(LocalDate date) {
		LocalDate day = date != null ? date : LocalDate.now(BANGKOK);
		LocalDateTime rangeStart = day.atStartOfDay();
		LocalDateTime rangeEndExclusive = day.plusDays(1).atStartOfDay();
		List<MissingCoop> cooperatives = repo.findMissing(rangeStart, rangeEndExclusive);
		return new MissingMilkAlert(day, cooperatives.size(), cooperatives);
	}
}
