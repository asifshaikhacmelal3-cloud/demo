# Simple Java Project

A basic Java project template.

## Project Structure

```
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── example/
│   │               ├── Main.java
│   │               └── Calculator.java
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── CalculatorTest.java
├── pom.xml
└── README.md
```

## Build and Run

### Using Maven

```bash
# Compile
mvn clean compile

# Run tests
mvn test

# Run the application
mvn exec:java -Dexec.mainClass="com.example.Main"

# Package
mvn package
```

## Requirements

- Java 11 or higher
- Maven 3.6 or higher
