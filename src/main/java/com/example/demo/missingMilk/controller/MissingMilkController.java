package com.example.demo.missingMilk.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.missingMilk.json.MissingMilkAlert;
import com.example.demo.missingMilk.service.MissingMilkService;

@RestController
@RequestMapping("/cooperatives")
public class MissingMilkController {

	private final MissingMilkService service;

	public MissingMilkController(MissingMilkService service) {
		this.service = service;
	}

	@GetMapping("/missing-milk")
	public MissingMilkAlert missing(
			@RequestParam(name = "date", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
		return service.missing(date);
	}
}
