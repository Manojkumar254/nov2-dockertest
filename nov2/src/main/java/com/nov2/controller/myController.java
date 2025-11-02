package com.nov2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class myController {
	
	@GetMapping("/message")
	public String getMessage() {
		return "HELLO MANOJ";
	}

}
