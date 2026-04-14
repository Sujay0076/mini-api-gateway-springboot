package com.gateway.filter;

import java.io.IOException;

import org.slf4j.*;
import org.springframework.stereotype.Component;

import com.gateway.service.RateLimiterService;
import com.gateway.service.RoutingService;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class GateWayFilter implements Filter {

	private final RateLimiterService rateLimiterService;
	private final RoutingService routingService;
	private final static Logger logger = LoggerFactory.getLogger(GateWayFilter.class);
	public GateWayFilter(RateLimiterService rateLimiterService,RoutingService routingService) {
		this.rateLimiterService = rateLimiterService;
		this.routingService = routingService;
	}
@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;
		  String uri= req.getRequestURI();
		  
		  if(uri.contains("/error")) {
			  chain.doFilter(request, response);
			  return;
		  }
		  String userId= req.getParameter("userId");
		  if(userId == null) {
			  logger.error("Invalid Request (userId missing)");
			  res.setStatus(400);
			  res.getWriter().write("userId required");
			  return;
		  }
		  boolean isAllowed = rateLimiterService.allowRequest(userId);
		 
		  if(isAllowed) {
			  	logger.info("Incoming request: "+uri);
				 routingService.checkingURLs(uri);
				 chain.doFilter(request, response);
		  }
		  else {
			  
			  res.setStatus(429);
			  res.getWriter().write("Too many requests");
			  logger.warn("userId= {" +userId+"} exceeded rate limit");
			  return;
		  }
		  
		 
	}
}
