# Calculator Service

A simple Java calculator that performs basic arithmetic operations:
- Addition
- Subtraction
- Multiplication
- Division (with zero-divisor check)

## Build and Run

### Prerequisites
- Java 11 or later
- Apache Maven 3.6+

### Build
```bash
mvn clean package
```

### Run
```bash
java -jar target/calculator-service-1.0.0.jar
```

### Run tests
```bash
mvn test
```

## Usage
The `Calculator` class exposes the following methods:
- `double add(double a, double b)`
- `double subtract(double a, double b)`
- `double multiply(double a, double b)`
- `double divide(double a, double b)` — throws `ArithmeticException` if `b == 0`

## Project Structure
```
.
├── pom.xml
├── src/
│   ├── main/java/com/example/calculator/
│   │   ├── Calculator.java
│   │   └── Main.java
│   └── test/java/com/example/calculator/
│       └── CalculatorTest.java
└── README.md
```

## Design Rationale
This service follows the architecture decision (ADR-001) to implement a simple Calculator class with object-oriented methods, ensuring readability, testability, and maintainability.
