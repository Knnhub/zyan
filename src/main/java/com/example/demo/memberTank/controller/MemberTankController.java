package com.example.demo.memberTank.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.memberTank.json.CooperativeMembers;
import com.example.demo.memberTank.service.MemberTankService;

@RestController
@RequestMapping("/cooperatives")
public class MemberTankController {

	private final MemberTankService service;

	public MemberTankController(MemberTankService service) {
		this.service = service;
	}

	@GetMapping("/{coopId}/members")
	public CooperativeMembers members(@PathVariable Integer coopId) {
		return service.members(coopId);
	}
}
