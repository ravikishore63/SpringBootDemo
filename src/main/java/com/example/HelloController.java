package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HelloWorldController {
	private final GreetingService greetingService;

	public HelloWorldController(GreetingService greetingService) {
		this.greetingService = greetingService;
	}

	@GetMapping("/hello")
	public String hello() {
		return "Hello, World!";
	}

	@GetMapping("/hello/{name}")
	public String helloWithName(@PathVariable String name) {
		return greetingService.getGreeting(name);
	}

	@GetMapping("/hello/{name}/count")
	public String getGreetingCount(@PathVariable String name) {
		int count = greetingService.getGreetingCount(name);
		return "Total greetings for " + name + ": " + count;
	}
}
