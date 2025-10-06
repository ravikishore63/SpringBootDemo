package com.example;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class GreetingServiceImpl implements GreetingService {
	private Map<String, Integer> greetingCounts = new HashMap<>();
    @Override
    public String getGreeting(String name) {
        return "Hello, " + name + "!";
    }

    @Override
    public int getGreetingCount(String name) {
        return greetingCounts.getOrDefault(name, 0);
    }
}