# Kennel Management System (Java)

Academic Java project series covering object-oriented design, UML modeling, inheritance patterns, and database persistence.

**Author:** Ivan Yanovich  
**Context:** University coursework (OOP & Software Design)

## Project Structure

| Module | Topic | Key Technologies |
|--------|-------|------------------|
| [mp1-oop-basics](mp1-oop-basics) | Classes, extent pattern, validation, serialization | Java, JUnit, I/O |
| [mp2-associations](mp2-associations) | UML associations, composition, cascade delete | Java, JUnit, Collections |
| [mp3-inheritance-patterns](mp3-inheritance-patterns) | Generalization/specialization patterns | Java, OOP |
| [mp4-hibernate](mp4-hibernate) | ORM persistence with relational database | Java, Hibernate, H2, Maven |

UML diagrams are in [docs/diagrams](docs/diagrams).

## Requirements

- **JDK 21**
- **Maven 3.9+**
- **IntelliJ IDEA** (recommended)

## Open in IntelliJ IDEA

1. **File → Open** and select this folder (`kennel-management-java`).
2. IntelliJ detects the root `pom.xml` as a Maven multi-module project.
3. Wait for Maven import to finish (Dependencies download on first open).
4. Set **Project SDK** to JDK 21 if prompted.

## Build & Test

From the project root:

```bash
mvn clean test
```

Run a specific module:

```bash
mvn -pl mp1-oop-basics test
mvn -pl mp2-associations test
mvn -pl mp4-hibernate exec:java
```

## Run Main Classes

| Module | Main class |
|--------|------------|
| mp1-oop-basics | `Main` |
| mp2-associations | `Main` |
| mp3-inheritance-patterns | `abstractpolymorphism.Main`, `dynamic.Main`, `multiaspect.Main`, `multiinheritance.Main`, `overlapping.Main` |
| mp4-hibernate | `org.example.Main` |

In IntelliJ: open a `Main.java` file and click the green run icon next to `main`.

## Domain Model

Shared domain: dogs, owners, kennels, and veterinary clinics. Each module builds on OOP concepts from the previous one:

- **MP1** — basic classes, extent tracking, Java serialization
- **MP2** — qualified/bidirectional associations, composition, association classes
- **MP3** — five inheritance/specialization design patterns
- **MP4** — JPA/Hibernate mapping to H2 database

## License

Academic project — for portfolio and educational purposes.
