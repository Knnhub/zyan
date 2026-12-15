package com.example.demo.notify.store;

import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.notify.MilkPushPaths;
import com.example.demo.notify.json.PushJob;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

@Component
public class PushJobStore {

	private static final TypeReference<List<PushJob>> JOBS = new TypeReference<>() {
	};

	private final JsonMapper mapper = JsonMapper.builder().build();
	private final Object lock = new Object();

	public void save(String token, LocalTime time) {
		synchronized (lock) {
			List<PushJob> jobs = read();
			List<PushJob> next = new ArrayList<>();
			boolean replaced = false;
			String clock = clock(time);
			for (PushJob job : jobs) {
				if (token.equals(job.token())) {
					next.add(new PushJob(token, clock, null));
					replaced = true;
				} else {
					next.add(job);
				}
			}
			if (!replaced) {
				next.add(new PushJob(token, clock, null));
			}
			write(next);
		}
	}

	public List<PushJob> due(LocalTime now, LocalDate today) {
		synchronized (lock) {
			String sentOn = today.toString();
			List<PushJob> due = new ArrayList<>();
			for (PushJob job : read()) {
				LocalTime time = LocalTime.parse(job.time());
				boolean sameMinute = time.getHour() == now.getHour() && time.getMinute() == now.getMinute();
				if (sameMinute && !sentOn.equals(job.lastSent())) {
					due.add(job);
				}
			}
			return due;
		}
	}

	public void markSent(String token, LocalDate day) {
		synchronized (lock) {
			List<PushJob> next = new ArrayList<>();
			for (PushJob job : read()) {
				if (token.equals(job.token())) {
					next.add(new PushJob(job.token(), job.time(), day.toString()));
				} else {
					next.add(job);
				}
			}
			write(next);
		}
	}

	private List<PushJob> read() {
		Path file = MilkPushPaths.jobs();
		if (!Files.isRegularFile(file)) {
			return List.of();
		}
		try {
			List<PushJob> jobs = mapper.readValue(Files.readString(file), JOBS);
			return jobs == null ? List.of() : jobs;
		} catch (Exception ex) {
			return List.of();
		}
	}

	private void write(List<PushJob> jobs) {
		Path file = MilkPushPaths.jobs();
		try {
			Path parent = file.getParent();
			if (parent != null) {
				Files.createDirectories(parent);
			}
			Path tmp = file.resolveSibling(file.getFileName() + ".tmp");
			Files.writeString(tmp, mapper.writeValueAsString(jobs));
			try {
				Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
			} catch (AtomicMoveNotSupportedException ex) {
				Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
			}
		} catch (Exception ex) {
			throw new IllegalStateException("Could not store the milk push job");
		}
	}

	private static String clock(LocalTime time) {
		return String.format("%02d:%02d", time.getHour(), time.getMinute());
	}
}
