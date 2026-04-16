I have a Spring Boot microservices project for a fitness tracking application.

Current services already created and working:
1. user-service
2. activity-service
3. ai-service
4. eureka-server
5. config-server
6. api-gateway

Current stack:
- Java 17
- Spring Boot
- Spring Cloud
- Eureka Discovery Client
- Spring Cloud Config
- API Gateway
- MongoDB
- RabbitMQ
- Maven

Important decision:
I do NOT want to use Keycloak now because it is making the project unnecessarily complex.
Instead, I want to implement simple and clean JWT-based authentication using Spring Security.

Your task:
Help me add JWT authentication properly to this existing microservices architecture.

What I want:
1. user-service should handle:
   - user registration
   - user login
   - password encryption using BCrypt
   - JWT token generation after successful login

2. api-gateway should:
   - validate JWT for protected routes
   - allow public routes like login and register
   - forward authenticated requests to downstream services

3. activity-service and ai-service should:
   - work behind the gateway
   - not require separate login logic
   - receive authenticated requests through gateway routing
   - optionally read user identity from headers/token if needed

4. I want role support also if possible:
   - USER
   - ADMIN

Please implement this in a simple and beginner-friendly way.
Do not use Keycloak.
Do not use OAuth authorization server setup.
Use only Spring Security + JWT.

Project requirements:
- Keep the code modular and clean
- Use latest stable Spring Security approach
- Use stateless authentication
- Disable session-based auth
- Use BCryptPasswordEncoder
- Use JWT filter / authentication filter properly
- Protect endpoints correctly
- Keep `/auth/login` and `/auth/register` public
- Protect activity and ai APIs
- Make gateway the main entry point for secured access

Expected output:
1. exact dependencies needed in pom.xml for each relevant service
2. all required classes with full code
3. security configuration classes
4. JWT utility class
5. authentication controller
6. login request and response DTOs
7. user entity/model changes if needed
8. service layer changes if needed
9. gateway filter configuration for JWT validation
10. application.properties changes
11. route configuration in gateway
12. any required annotations/config changes
13. explanation of where each file should be placed

Very important:
- My existing project already has multiple services, so do NOT generate a monolithic project.
- Modify the design according to microservices architecture.
- Keep implementation minimal but production-style enough for learning/demo.
- Avoid outdated Spring Security syntax like WebSecurityConfigurerAdapter.
- Use SecurityFilterChain.
- Mention clearly which code belongs in:
  - user-service
  - api-gateway
  - activity-service
  - ai-service

Preferred flow:
- User registers in user-service
- User logs in in user-service
- user-service returns JWT
- Client sends JWT in Authorization header
- api-gateway validates token
- gateway forwards request to activity-service or ai-service

If needed, also suggest whether token validation should happen only in gateway or in each service, but implement the simplest correct version first.

Please generate the code step by step with file names and package names.