# GEMINI.md

## Project Overview

This is a Spring Boot project for testing and experimenting with the [embabel](https://github.com/embabel/embabel) framework. The project is configured to use `embabel-agent` to create and run AI agents.

The application uses Docker Compose to run different Large Language Models (LLMs) via Ollama. The `compose.yaml` file is configured to run `llama3.2` and `qwen3` models.

The main application class is `dev.nathanlively.embabel_tests.Application`, which is a standard Spring Boot application.

## Building and Running

### Prerequisites

*   Java 25
*   Maven
*   Docker

### Building the Project

To build the project, run the following command:

```bash
./mvnw clean install
```

### Running the Application

To run the application, use the following command:

```bash
./mvnw spring-boot:run
```

### Running Tests

To run the tests, use the following command:

```bash
./mvnw test
```

### Running with Docker Compose

To start the LLM services defined in `compose.yaml`, run the following command:

```bash
docker-compose up -d
```

## Development Conventions

This project follows standard Spring Boot and Maven conventions.

*   Source code is located in `src/main/java`.
*   Test code is located in `src/test/java`.
*   Dependencies are managed in `pom.xml`.
