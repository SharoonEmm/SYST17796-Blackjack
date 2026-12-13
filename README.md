
# Blackjack Game

## SYST17796 - Fundamentals of Software Design
Sheridan College - Fall 2026

## Team Members

- Mahboubeh Nosratiabarghouei
- April Margaux Joves
- Sharoon Emmanuel
- Kalkin Brijesh

## Project Description

A console-based Blackjack game developed in Java using
the provided SYST17796 starter code and object-oriented
design principles.

The player competes against a computer-controlled dealer
using a points-based betting system.

## Game Features

- Player registration
- Starting balance of 100 points
- Points-based betting
- Standard 52-card deck
- Hit and Stand options
- Automatic dealer behaviour
- Ace value calculation
- Blackjack, bust and push detection
- Balance updates
- Input validation
- Replay and exit options

## Development Tools

- Java
- Apache NetBeans IDE
- Apache Ant
- Git and GitHub
- JUnit 5
- Visual Paradigm

## Running the Game

1. Clone or download the GitHub repository.
2. Open the project in Apache NetBeans.
3. Select Clean and Build.
4. Run the project.

Main class:

ca.sheridancollege.project.models.BlackjackGame

## Running Unit Tests

The project includes 42 JUnit 5 unit tests.

Download the JUnit Platform Console Standalone 1.10.3
JAR file from:

https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.3/junit-platform-console-standalone-1.10.3.jar

Place the JAR file in the project root directory.

Clean and build the project in NetBeans.

Open Command Prompt in the project root directory.

Compile the test classes:

```cmd
javac -cp "build/classes;junit-platform-console-standalone-1.10.3.jar" -d build/test/classes test/ca/sheridancollege/project/models/*.java
```

Execute the tests using the standalone JUnit runner:

```cmd
java -jar junit-platform-console-standalone-1.10.3.jar execute --class-path "build/classes;build/test/classes" --scan-class-path --include-engine junit-jupiter
```

## Testing Results

- Java compilation: Successful
- Manual gameplay testing: Completed
- Automated unit tests: 42 passed
- Failed unit tests: 0

## References

- SYST17796 provided Java starter code
- Blackjack Deliverable 1
- Blackjack Deliverable 2
- Bicycle Cards: https://bicyclecards.com/how-to-play/blackjack
