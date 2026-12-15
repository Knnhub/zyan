package com.example.demo.daily.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.daily.json.DailyMilkQuantity;
import com.example.demo.daily.service.MilkDailyService;

@RestController
@RequestMapping("/milk")
public class MilkDailyController {

	private final MilkDailyService service;

	public MilkDailyController(MilkDailyService service) {
		this.service = service;
	}

	@GetMapping("/daily")
	public DailyMilkQuantity daily(
			@RequestParam(name = "date", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
			@RequestParam(name = "start", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
			@RequestParam(name = "end", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
		return service.daily(date, start, end);
	}
}
