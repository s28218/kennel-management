# MP4 — Hibernate Persistence

Maven module with Hibernate ORM and H2 relational database.

## Features

- JPA entity mapping (`@Entity`, `@OneToMany`, `@ManyToOne`)
- JOINED table inheritance: `VetClinic` → `EmergencyVetClinic`
- HQL queries for CRUD
- Validation in entity setters
- `@Transient` derived attributes
- H2 file database: `~/mp4-db` (created on first run)

## Run

```bash
mvn exec:java
```

Requires network on first run for Maven dependency download.

## UML

See [../docs/diagrams/mp4-uml.pdf](../docs/diagrams/mp4-uml.pdf)
