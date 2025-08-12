package com.example.kafkademo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafkademo.producer.Producer;

@RestController
@RequestMapping("/api")
public class Mycontroller {
	@Autowired
	private Producer producer;

	@GetMapping("/cc")
	public String getMsg(@RequestParam String msg) {
		producer.sendMessage(msg);
		return "message sent successfully";

	}

}
