# Low-Level Design Notes

My revision notes for Low-Level Design (LLD), with one small runnable example per topic.

**Low-Level Design** is deciding which classes a system needs, what each class does, and how they work together.

## Contents

1. [OOP Basics](#1-oop-basics)
2. [Design Principles](#2-design-principles)
3. [Design Patterns](#3-design-patterns)
4. [Often Confused](#4-often-confused)
5. [Progress](#5-progress)
6. [How to Run](#6-how-to-run)

## 1. OOP Basics

Examples are in C++.

**Class and object:** a class is a blueprint, and an object is a real thing built from it. Example: [Car](01_OOPsBasic/01_Classes_And_Objects/Car.cpp)

### The four pillars

| Pillar | Meaning | Example |
|---|---|---|
| Abstraction | Show what it does, hide how it does it | [Payment](01_OOPsBasic/02_OOP_Pillars/abstraction.cpp) |
| Encapsulation | Keep data private, and change it only through methods | [Bank account](01_OOPsBasic/02_OOP_Pillars/encapsulation.cpp) |
| Inheritance | A child class reuses the code of its parent | [Animal and Dog](01_OOPsBasic/02_OOP_Pillars/inheritance.cpp) |
| Polymorphism | Same method call, different behavior for each object | To do |

### Class relationships

Ordered from weakest to strongest.

| Relationship | Meaning | Example |
|---|---|---|
| Dependency | Uses it for a moment, usually as a method parameter | [Document uses a Printer](01_OOPsBasic/03_Class_Relationship/dependency.cpp) |
| Association | Knows it and keeps a link to it | [Person has a Car](01_OOPsBasic/03_Class_Relationship/association.cpp) |
| Aggregation | Whole and part, but the part can live alone | [Team has Players](01_OOPsBasic/03_Class_Relationship/aggregation.cpp) |
| Composition | Whole and part, and the part dies with the whole | [House owns Rooms](01_OOPsBasic/03_Class_Relationship/composition.cpp) |

## 2. Design Principles

Examples are in Java. Most files show a bad version and a good version side by side.

### Core principles

| Principle | Remember | Warning sign |
|---|---|---|
| [DRY](02_Design_Principles/DRY/Main.java): Don't Repeat Yourself | Write each piece of logic in one place | Copy-pasted code |
| [KISS](02_Design_Principles/KISS/Main.java): Keep It Simple, Stupid | Choose the simplest solution that works | Many classes for a small job |
| [YAGNI](02_Design_Principles/YAGNI/Main.java): You Aren't Gonna Need It | Build only what is needed today | "We might need this later" |
| [LoD](02_Design_Principles/LOD/Main.java): Law of Demeter | Talk only to close friends | `a.getB().getC().getName()` |
| [SoC](02_Design_Principles/Separation_of_Concerns/Main.java): Separation of Concerns | Keep different kinds of work in different places | One method validates, calculates, saves and sends emails |
| [Cohesion and Coupling](02_Design_Principles/Cohesion_and_Coupling/Main.java) | High cohesion inside a class, low coupling between classes | Unrelated methods in one class, or one change that forces edits in many classes |
| [Composition Over Inheritance](02_Design_Principles/Composition_Over_Inheritance/Main.java) | Combine small objects instead of extending a parent | Class names that combine features, like `FlyingBowCharacter` |

### SOLID

| | Principle | Remember | Warning sign |
|---|---|---|---|
| **S** | [Single Responsibility](02_Design_Principles/SOLID/Single_Responsibility_Principle/Main.java) | One class, one job | You need "and" to describe the class |
| **O** | [Open/Closed](02_Design_Principles/SOLID/Open_Closed_Principle/Main.java) | Add new code, don't edit old code | An if-else chain that keeps growing |
| **L** | [Liskov Substitution](02_Design_Principles/SOLID/Liskov_Substitution_Principle/Main.java) | A child works anywhere its parent works | A child method that only throws an error |
| **I** | [Interface Segregation](02_Design_Principles/SOLID/Interface_Segregation_Principle/Main.java) | Many small interfaces, not one big one | Empty methods written only to satisfy an interface |
| **D** | [Dependency Inversion](02_Design_Principles/SOLID/Dependency_Inversion_Principle/Main.java) | Depend on interfaces, not concrete classes | A class creates its own helpers with `new` |

## 3. Design Patterns

Examples are in Java.

| Type | Question it answers |
|---|---|
| Creational | How do I create objects? |
| Structural | How do I combine classes and objects? |
| Behavioral | How do objects communicate and share work? |

### Singleton (Creational)

A class has only one object, and everyone shares it. Used for caches, loggers, configuration and connection pools.

All seven versions are in [Singleton/Main.java](03_Design_Patterns/Creational/Singleton/Main.java). *Lazy* means the object is created only when it is first needed.

| Version | Lazy? | Thread-safe? | Remember |
|---|---|---|---|
| Lazy | Yes | **No** | Breaks with many threads |
| Synchronized | Yes | Yes | Slow, locks on every call |
| Double-Checked Locking | Yes | Yes | Fast, but needs `volatile` |
| Eager | No | Yes | Simple, may waste memory |
| Bill Pugh | Yes | Yes | Best choice when you need lazy |
| Enum | No | Yes | Safest and shortest |
| Static Block | No | Yes | Eager, plus exception handling |

## 4. Often Confused

| Pair | Difference |
|---|---|
| Abstraction and Encapsulation | Abstraction hides **how it works**. Encapsulation protects **the data**. |
| Aggregation and Composition | Delete the team and the players still exist. Delete the house and its rooms are gone. |
| KISS and YAGNI | KISS: build it **simply**. YAGNI: don't build it **yet**. |
| Separation of Concerns and Single Responsibility | SoC splits by **kind of work**, at any level. SRP splits by **reason to change**, for a class or module. |
| Cohesion and Coupling | Cohesion looks **inside one class**: do its parts belong together? Coupling looks **between classes**: how much do they depend on each other? |
| Inheritance and Composition | Inheritance is **is-a**, fixed when you write the class. Composition is **has-a**, and its parts can be swapped while the program runs. |
| Single Responsibility and Interface Segregation | SRP keeps **classes** focused. ISP keeps **interfaces** small. |
| Open/Closed and Dependency Inversion | OCP is the **goal**: add features without editing old code. DIP is a common **way** to get there. |

## 5. Progress

- [ ] **OOP Basics**
  - [x] Classes and objects
  - [x] Abstraction, encapsulation, inheritance
  - [ ] Polymorphism
  - [x] Class relationships
- [x] **Design Principles**
  - [x] DRY, KISS, YAGNI, Law of Demeter, Separation of Concerns, Cohesion and Coupling, Composition Over Inheritance
  - [x] SOLID
- [ ] **Design Patterns**
  - [x] Singleton
  - [ ] Builder and other creational patterns
  - [ ] Structural patterns
  - [ ] Behavioral patterns
- [ ] **UML Diagrams**
- [ ] **LLD Problems** (such as Parking Lot)

## 6. How to Run

Run these from the root of the repository. Every file works on its own.

**Java** (tested on JDK 25)

```bash
java 02_Design_Principles/DRY/Main.java
```

**C++**

```bash
g++ -std=c++17 01_OOPsBasic/02_OOP_Pillars/abstraction.cpp -o example.out
./example.out
```
