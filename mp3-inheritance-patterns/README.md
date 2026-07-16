# MP3 — Inheritance Patterns

Five independent packages demonstrating generalization/specialization patterns in OOP.

## Packages

| Package | Pattern | Entry point |
|---------|---------|-------------|
| `abstractpolymorphism` | Abstract class + polymorphism | `abstractpolymorphism.Main` |
| `dynamic` | Dynamic reclassification | `dynamic.Main` |
| `multiinheritance` | Multiple inheritance via interface | `multiinheritance.Main` |
| `multiaspect` | Multi-aspect inheritance (Dog × Owner) | `multiaspect.Main` |
| `overlapping` | Overlapping roles with `EnumSet` | `overlapping.Main` |

## Run in IntelliJ

Open any `Main.java` inside a package and run it directly.

Example from command line:

```bash
mvn -pl mp3-inheritance-patterns exec:java -Dexec.mainClass=dynamic.Main
```

## UML

See [../docs/diagrams/mp3-uml.pdf](../docs/diagrams/mp3-uml.pdf)
