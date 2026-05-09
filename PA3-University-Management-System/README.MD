# University Student Management System

A comprehensive Java simulation of a university's academic management infrastructure. The system is designed to handle the complex relationships between academic personnel, students, departments, programs, and course enrollments while generating highly structured academic reports.

> **Academic Disclaimer:** This project was developed as part of the BBM104 Introduction to Programming Laboratory II course at Hacettepe University. The core requirements and data relationships were defined by the curriculum. The object-oriented architecture, custom exception management, and multi-file data synchronization logic were developed entirely by me.

## Technical Environment
* **Language:** Java 8 (Oracle)
* **Paradigm:** Strict Object-Oriented Programming (OOP)
* **Core Principles:** Interfaces, Abstraction, Polymorphism, and Relational Data Modeling.

## Implementation Details & Logic

This system acts as a relational data engine, parsing multiple disconnected data sources and linking them through robust OOP structures.

* **Interface-Driven Design:** Implemented the `Assignable` interface to establish a polymorphic contract. Both `Student` and `AcademicMember` classes implement this interface differently, allowing the system to handle course enrollments and instructor assignments through a unified workflow.
* **Complex Data Synchronization:** Engineered a robust data ingestion layer (`ReadsInfo`) that simultaneously parses 6 distinct batch files (persons, departments, programs, courses, assignments, grades). The system uses multiple `HashMap` collections to link these entities in O(1) time complexity, effectively simulating a relational database memory model.
* **Custom Exception Architecture:** Expanded the custom error-handling paradigm with domain-specific exceptions (e.g., `InvalidAcademicMember`, `InvalidProgram`, `InvalidGrade`). The `AssignmentManager` uses these to cleanly intercept logical violations without halting the batch processing pipeline.
* **Automated Academic Processing:** Developed the `GradeControl` utility to parse letter grades, validate inputs against university standards, and dynamically compute cumulative Grade Point Averages (GPA) weighted by course credits.

## Business Rules Enforced
* **Enrollment Validation:** The system proactively blocks assignments involving non-existent users, unregistered courses, or mismatched academic programs.
* **Hierarchical Reporting:** Generates detailed, hierarchical output logs encompassing department statistics, program structures, course grade distributions, and individual student transcripts.

## Execution

The system requires multiple initialized data files passed via command-line arguments and outputs the processed results to a target file:

```bash
javac Main.java
java Main persons.txt departments.txt programs.txt courses.txt assignments.txt grades.txt output.txt