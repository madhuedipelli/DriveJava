# Running Each Part

This repository now uses Maven as the build tool.

## Prerequisites
- Java 17 installed
- Maven 3.9+ installed

## Build Everything
```bash
mvn clean install
```

## Run Parts Independently

### Part 1
```bash
mvn -pl part1-java-core exec:java
```

### Part 2
```bash
mvn -pl part2-design-patterns-for-spring-boot exec:java
```

### Part 3
```bash
mvn -pl part3-spring-core spring-boot:run
```

### Part 4
```bash
mvn -pl part4-spring-boot-basics spring-boot:run
```

### Part 5
```bash
mvn -pl part5-spring-mvc spring-boot:run
```

Then open `http://localhost:8080/hello`

### Part 6
```bash
mvn -pl part6-layered-architecture spring-boot:run
```

Then open `http://localhost:8080/products/sample`

### Part 7
```bash
mvn -pl part7-jpa-dtos-exception-handling spring-boot:run
```

Examples:
```bash
curl -X POST http://localhost:8080/products -H "Content-Type: application/json" -d '{"name":"Keyboard"}'
curl http://localhost:8080/products/1
```

### Part 8
```bash
mvn -pl part8-configuration-management spring-boot:run
```

Use a profile:
```bash
mvn -pl part8-configuration-management spring-boot:run -Dspring-boot.run.profiles=dev
mvn -pl part8-configuration-management spring-boot:run -Dspring-boot.run.profiles=prod
```

Then open `http://localhost:8080/config`

### Part 9
```bash
mvn -pl part9-testing spring-boot:run
mvn -pl part9-testing test
```

Then open `http://localhost:8080/health-message`

### Part 10
```bash
mvn -pl part10-microservices-architecture spring-boot:run
```

Then open `http://localhost:8080/service-info`

## Notes
- Run one Spring Boot part at a time on port `8080`, or change the port when needed.
- Parts 1 and 2 are plain Java modules.
- Parts 3 to 10 are Spring-based modules.
