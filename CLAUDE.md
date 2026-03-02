# CLAUDE.md - AI Agent Spring Boot Project

## Project Overview
A Spring Boot application for AI Agent development, using Spring AI with OpenAI integration.

## Tech Stack
- **Java 21** + **Spring Boot 3.4.3**
- **Spring AI 1.0.0-M6** (OpenAI starter)
- **Lombok** for boilerplate reduction
- **Maven** build system

## Project Structure
```
src/main/java/com/example/agent/
├── AiAgentApplication.java       # Entry point
├── config/                        # Configuration classes
├── controller/
│   └── AgentController.java       # REST API endpoints
├── model/
│   ├── ChatRequest.java           # Request DTO
│   └── ChatResponse.java          # Response DTO
└── service/
    └── AgentService.java          # Core agent logic with session management
```

## Build & Run Commands
```bash
./mvnw spring-boot:run              # Run the application
./mvnw clean package                 # Build JAR
./mvnw test                          # Run tests
```

## Configuration
- Set `OPENAI_API_KEY` environment variable before running
- Application config in `src/main/resources/application.yml`
- Default port: 8080

## API Endpoints
| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/agent/chat` | Send a message to the agent |
| DELETE | `/api/agent/session/{sessionId}` | Clear a session |
| GET | `/api/agent/health` | Health check |

## Conventions
- Use Lombok annotations (`@Data`, `@RequiredArgsConstructor`, etc.)
- DTOs go in `model/` package
- Business logic goes in `service/` package
- REST endpoints go in `controller/` package
- Keep configuration in `application.yml` (not `.properties`)
