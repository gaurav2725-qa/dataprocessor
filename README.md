# Java Foundation Project - DataProcessor

A Java project built to learn core Java concepts used in 
enterprise automation frameworks.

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
