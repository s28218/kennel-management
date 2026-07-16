# MP1 — OOP Basics

First module: core domain classes with validation, derived attributes, and object persistence.

## Features

- `ObjectPlus` extent pattern (automatic instance tracking per class)
- `Dog` and `Owner` with bidirectional association
- Derived attribute: dog age from birth date
- Multi-value attribute: commands list
- Optional attribute: nickname
- Java serialization via `Serializer` (`dogs.bin`)

## Run

```bash
mvn exec:java
mvn test
```

## UML

See [../docs/diagrams/mp1-uml.pdf](../docs/diagrams/mp1-uml.pdf)
