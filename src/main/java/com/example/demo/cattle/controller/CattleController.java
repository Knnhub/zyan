package com.example.demo.cattle.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.cattle.json.CooperativeCattleCount;
import com.example.demo.cattle.service.CattleService;

@RestController
@RequestMapping("/cooperatives")
public class CattleController {

	private final CattleService service;

	public CattleController(CattleService service) {
		this.service = service;
	}

	@GetMapping("/{coopId}/cattle")
	public CooperativeCattleCount cattle(@PathVariable Integer coopId) {
		return service.countByType(coopId);
	}
}
