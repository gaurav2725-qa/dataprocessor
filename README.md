# Java Foundation Project - DataProcessor

A Java project built to learn core Java concepts used in 
enterprise automation frameworks.

## Description and workflow

**Description:** A Java learning project demonstrating a small student-data processing pipeline using a
simple, unquoted CSV format.

**Workflow:**
1. `StudentReader` reads student rows from the input.
2. `StudentProcessor` applies filters and calculates age statistics using the model and
   utility classes.
3. TestNG unit tests and Maven verification validate the project.

**Run and validate:** Run `mvn clean verify` to execute tests and package verification.

## Tech Stack
- Java 17
- Maven

## Project Structure
src/
└── main/
    └── java/
        └── com/dataprocessor/
            ├── model/       # Data models
            ├── processor/   # Business logic
            ├── reader/      # Data reading
            └── util/        # Utility classes

## Classes Built
- `Student.java` - Model class with encapsulation, 
   constructor, getters, setters, toString
- `StudentReader.java` - Reads simple, unquoted comma-separated student rows
- `StudentProcessor.java` - Filters students and calculates age statistics

## Concepts Covered
- OOP - Classes and Objects
- Encapsulation
- Constructors
- Maven project structure
- Package organisation
- Unit testing with TestNG

## Validation

Run the unit tests and package verification with:

```shell
mvn clean verify
```

GitHub Actions runs this command on Java 17 for pushes and pull requests.
