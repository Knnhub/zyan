package com.example.demo.notify.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.notify.json.MilkNotify;
import com.example.demo.notify.json.MilkNotifyPeriod;
import com.example.demo.notify.json.PushJob;
import com.example.demo.notify.json.PushRegistration;
import com.example.demo.notify.store.PushJobStore;

@Service
public class MilkPushService {

	private static final Logger log = LoggerFactory.getLogger(MilkPushService.class);
	private static final ZoneId BANGKOK = ZoneId.of("Asia/Bangkok");
	private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("H:mm");

	private final PushJobStore jobs;
	private final MilkNotifyService milk;
	private final FirebaseMilkSender firebase;

	public MilkPushService(PushJobStore jobs, MilkNotifyService milk, FirebaseMilkSender firebase) {
		this.jobs = jobs;
		this.milk = milk;
		this.firebase = firebase;
	}

	public PushRegistration register(String token, String time) {
		if (token == null || token.isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "token is required");
		}
		LocalTime clock = parseTime(time);
		jobs.save(token.trim(), clock);
		return new PushRegistration(String.format("%02d:%02d", clock.getHour(), clock.getMinute()));
	}

	@Scheduled(cron = "0 * * * * *", zone = "Asia/Bangkok")
	public void deliverDue() {
		deliverDue(LocalDateTime.now(BANGKOK));
	}

	void deliverDue(LocalDateTime now) {
		LocalDate day = now.toLocalDate();
		var due = jobs.due(now.toLocalTime(), day);
		if (due.isEmpty()) {
			return;
		}
		MilkNotify report;
		try {
			report = milk.notify(day, null);
		} catch (RuntimeException ex) {
			log.warn("Milk quantity was not loaded");
			return;
		}
		String body = body(report);
		for (PushJob job : due) {
			if (firebase.send(job.token(), "น้ำนมดิบ", body)) {
				jobs.markSent(job.token(), day);
			}
		}
	}

	private static LocalTime parseTime(String time) {
		if (time == null || time.isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "time is required");
		}
		try {
			return LocalTime.parse(time.trim(), CLOCK);
		} catch (DateTimeParseException ex) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "time must be HH:mm");
		}
	}

	private static String body(MilkNotify report) {
		StringBuilder text = new StringBuilder();
		for (MilkNotifyPeriod row : report.periods()) {
			if (text.length() > 0) {
				text.append(' ');
			}
			String label = "morning".equals(row.period()) ? "เช้า" : "บ่าย";
			text.append(label)
					.append(' ')
					.append(String.format(Locale.US, "%.1f", row.quantity()))
					.append(" กก.");
		}
		return text.toString();
	}
}
