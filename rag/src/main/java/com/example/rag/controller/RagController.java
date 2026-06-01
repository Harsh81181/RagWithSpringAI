package com.example.rag.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.rag.service.RagService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class RagController {

	@Autowired
	private RagService service;
	
	@GetMapping("load")
	public String loadData() {
		return service.loadData();
	}
	
	@GetMapping("ask")
	public String askQuestion(@RequestParam String query,@RequestParam String userId) {
		return service.askQuestion(query,userId);
	}
	
	
}
