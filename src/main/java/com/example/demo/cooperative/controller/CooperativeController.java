package com.example.demo.cooperative.controller;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.cooperative.model.TbCooperative;
import com.example.demo.cooperative.repository.CooperativeRepository;

@RestController
@RequestMapping("/cooperatives")
public class CooperativeController {

	private final CooperativeRepository repo;

	public CooperativeController(CooperativeRepository repo) {
		this.repo = repo;
	}

	@GetMapping
	public List<TbCooperative> list() {
		return repo.findAll(PageRequest.of(0, 20)).getContent();
	}
}
