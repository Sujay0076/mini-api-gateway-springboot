package com.gateway.service;

public interface RateLimiterService {
	boolean allowRequest(String userId);
}
