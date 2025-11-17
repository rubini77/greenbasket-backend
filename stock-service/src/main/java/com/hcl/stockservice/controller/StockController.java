package com.hcl.stockservice.controller;

import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock")
public class StockController {
	@GetMapping("/random/{startIndex}")
	public int generateRandomStockValue(@PathVariable int startIndex) {
		Random random = new Random();
		return random.nextInt(46) + startIndex;
	}
}
