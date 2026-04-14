package com.gateway.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.gateway.service.RateLimiterService;

@Service
public class RateLimiterServiceImpl implements RateLimiterService {
	
	private Map<String,List<Long>> userRequests = new ConcurrentHashMap<>();
	private final int LIMIT = 5;
	private final long WINDOW = 60 * 1000;
	@Override
	public boolean allowRequest(String userId) {
		long currentTime = System.currentTimeMillis();
		List<Long> timestamps = userRequests.getOrDefault(userId, new ArrayList<>());
		timestamps.removeIf(time -> (currentTime - time) > WINDOW);
		
		if(timestamps.size() >= LIMIT) {
			return false;
		}
		timestamps.add(currentTime);
		userRequests.put(userId, timestamps);
		return true;
	}
}
