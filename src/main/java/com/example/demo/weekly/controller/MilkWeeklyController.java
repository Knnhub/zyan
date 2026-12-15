package com.example.demo.weekly.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.weekly.json.WeeklyMilkQuantity;
import com.example.demo.weekly.service.MilkWeeklyService;

@RestController
@RequestMapping("/milk")
public class MilkWeeklyController {

	private final MilkWeeklyService service;

	public MilkWeeklyController(MilkWeeklyService service) {
		this.service = service;
	}

	@GetMapping("/weekly")
	public WeeklyMilkQuantity weekly(
			@RequestParam(name = "start", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
			@RequestParam(name = "end", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
		return service.weekly(start, end);
	}
}
