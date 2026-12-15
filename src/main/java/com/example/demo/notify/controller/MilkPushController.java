package com.example.demo.notify.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.notify.json.PushRegistration;
import com.example.demo.notify.json.PushRegistrationRequest;
import com.example.demo.notify.service.MilkPushService;

@RestController
@RequestMapping("/milk")
public class MilkPushController {

	private final MilkPushService service;

	public MilkPushController(MilkPushService service) {
		this.service = service;
	}

	@PostMapping("/push")
	public PushRegistration register(@RequestBody PushRegistrationRequest request) {
		if (request == null) {
			return service.register(null, null);
		}
		return service.register(request.token(), request.time());
	}
}
