package com.example.demo.notify.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.notify.json.MilkNotify;
import com.example.demo.notify.service.MilkNotifyService;

@RestController
@RequestMapping("/milk")
public class MilkNotifyController {

	private final MilkNotifyService service;

	public MilkNotifyController(MilkNotifyService service) {
		this.service = service;
	}

	@GetMapping("/notify")
	public MilkNotify notify(
			@RequestParam(name = "date", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
			@RequestParam(name = "period", required = false) String period) {
		return service.notify(date, period);
	}
}
