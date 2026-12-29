# Low-Level Design (LLD) 📐

A comprehensive collection of notes and code implementations created while learning Low-Level Design concepts.

## 📖 About

This repository contains my personal notes, code examples, and implementations as I learn and practice Low-Level Design (LLD). It serves as a reference for object-oriented design principles, design patterns, and real-world system design problems.

## 🎯 What is Low-Level Design?

Low-Level Design focuses on:
- **Class diagrams** and object relationships
- **Design patterns** (Creational, Structural, Behavioral)
- **SOLID principles** and clean code practices
- **Object-Oriented Programming** concepts
- **Code architecture** for scalable systems

## 📚 Topics Covered

**[01 - OOP Basics](01_OOPsBasic/)** (C++)
- [x] [Classes and Objects](01_OOPsBasic/01_Classes_And_Objects/)
- [ ] [OOP Pillars](01_OOPsBasic/02_OOP_Pillars/)
  - [x] Abstraction, Encapsulation, Inheritance
  - [ ] Polymorphism
- [x] [Class Relationships](01_OOPsBasic/03_Class_Relationship/): Association, Aggregation, Composition, Dependency

**[02 - Design Principles](02_Design_Principles/)** (Java)
- [x] [DRY](02_Design_Principles/DRY/)
- [x] [KISS](02_Design_Principles/KISS/)
- [x] [YAGNI](02_Design_Principles/YAGNI/)
- [x] [Law of Demeter](02_Design_Principles/LOD/)
- [x] [SOLID](02_Design_Principles/SOLID/)

**[03 - Design Patterns](03_Design_Patterns/)** (Java)
- [ ] Creational Patterns
  - [x] [Singleton](03_Design_Patterns/Creational/Singleton/)
  - [ ] Builder
- [ ] Structural Patterns
- [ ] Behavioral Patterns

**Up next**
- [ ] UML Diagrams
- [ ] Object-Oriented Design Problems
- [ ] Real-world System Designs

## 🚀 How to Run

Each example is self-contained. Run these from the repository root.

Java (tested on JDK 25):

```bash
java 02_Design_Principles/KISS/Main.java
```

C++:

```bash
g++ -std=c++17 01_OOPsBasic/02_OOP_Pillars/inheritance.cpp -o example.out && ./example.out
```

## 🛠️ Tech Stack

- **Java:** design principles and design patterns
- **C++:** OOP basics

## 📝 Note

This is a learning repository and is continuously being updated as I progress through different LLD concepts.

---

⭐ If you find this helpful, feel free to star the repository!