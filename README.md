# Java Local Artifact Demo

A Maven multi-module project demonstrating local artifact dependencies in Java.

## Project Structure

- **password-generator**: Library module that generates random passwords
- **my-project**: Consumer module that uses the password-generator library

## Prerequisites

- Java 8 or higher
- Maven 3.6+

## Building the Project

1. Build and install the password-generator library:
```bash
cd password-generator
mvn clean install
```

2. Build the consumer project:
```bash
cd my-project
mvn clean package
```

## Running

Execute the application:
```bash
cd my-project
java -jar target/password-consumer-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## Modules

### password-generator
Provides password generation functionality with customizable length and character sets.

### my-project
Demonstrates usage of the password-generator library as a local Maven dependency.

