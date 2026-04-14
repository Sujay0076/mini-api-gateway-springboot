# Mini API Gateway - Spring Boot

A production-style Mini API Gateway built using Spring Boot that demonstrates core backend system design concepts like rate limiting, request filtering, routing, and logging.

---

##  Features

- Rate Limiting using Sliding Window Algorithm  
- Request Filtering using Servlet Filters  
- API Routing (Chat/User simulation)  
- Proper HTTP Status Handling (400, 429)  
- Structured Logging using SLF4J  

---

##  How It Works

Client requests pass through a **Gateway Filter** before reaching the controller:

Client → Gateway Filter → Rate Limiter → Routing → Controller

- Requests are validated (userId check)
- Rate limiting is applied
- Routing logic determines service type
- Requests are either blocked or forwarded

---

## Tech Stack

- Java  
- Spring Boot  
- Servlet Filters  
- SLF4J Logging  

---

##  Testing

Use Postman or browser
