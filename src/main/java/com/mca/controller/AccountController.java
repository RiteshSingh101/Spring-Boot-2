package com.mca.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mca.dto.AccountDTO;

@RestController
public class AccountController {
	
	@Autowired
	private AccService service;
	
	@PostMapping("/transfer")
	public String postMethodName(@RequestBody AccountDTO dto) {
		service.transfer(dto.getFrom(), dto.getTo(), dto.getAmount());
		return "Transfer money";
	}
}
