package com.gateway.serviceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.gateway.service.RoutingService;

@Component
public class RoutingServiceImpl implements RoutingService {
	private static final Logger logger = LoggerFactory.getLogger(RoutingService.class);
@Override
	public void checkingURLs(String uri) {
		// TODO Auto-generated method stub
	if(uri.contains("/chat")) {
		  logger.info("Routing to chat service..");
	  }
	  else if(uri.contains("/user")) {
		  logger.info("Routing to user service..");
	  }
	  else {
		  logger.info("Unknown Routing..");
	  } 
		
	}
	
	
	
}
