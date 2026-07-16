# MP2 — UML Associations

Extends the domain model with advanced UML relationship patterns and lifecycle management.

## Features

- **Qualified association** — `Owner` ↔ `Dog` with string qualifier (e.g. "Home")
- **Bidirectional association** — `Dog` ↔ `VetClinic`
- **Composition** — `Kennel` owned by exactly one `Dog`
- **Association class** — `Visit` links dog, clinic, date, and diagnosis
- **Cascade delete** — `delete()` methods with proper link cleanup
- **JUnit tests** — 19+ test cases

## Run

```bash
mvn exec:java
mvn test
```

## UML

See [../docs/diagrams/mp2-uml.pdf](../docs/diagrams/mp2-uml.pdf)
