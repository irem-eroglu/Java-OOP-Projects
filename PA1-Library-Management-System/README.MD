# University Library Management System

A robust simulation of a centralized library management environment designed to handle complex business rules, user authorizations, and inventory lifecycle management.

> **Academic Disclaimer:** This project was developed as part of the BBM104 Introduction to Programming Laboratory II course at Hacettepe University. The architectural requirements and business constraints were provided by the department. The full logic implementation, object-oriented design, and data synchronization were developed entirely by me.

## Technical Environment
* **Language:** Java 8 (Oracle)
* **Paradigm:** Strict Object-Oriented Programming (OOP)
* **Core Principles:** Inheritance, Encapsulation, and Polymorphism.

## Implementation Details & Logic

This system utilizes a modular class hierarchy to manage different library entities with varying access levels and constraints.

* **Inheritance & Polymorphism:** Implemented a base `LibraryUser` hierarchy (Student, AcademicMember, Guest) and a `LibraryItem` hierarchy (Book, Magazine, DVD). This allows the system to dynamically apply different borrowing durations and item limits based on the user's role at runtime.
* **Date & Penalty Management:** Used `java.time.LocalDate` to handle real-time date arithmetic. The system calculates overdue periods and applies incremental financial penalties based on specific user-type thresholds.
* **Relational Mapping:** Leveraged `HashMap` and `ArrayList` to manage the relationship between users and borrowed items, ensuring O(1) lookup efficiency for availability checks.
* **Batch Command Processing:** The system parses complex sequential instructions from external files, managing the state of the library inventory across multiple borrowing and return cycles.

## Business Rules Enforced
* **Role-Based Constraints:** Automated restriction checks (e.g., Guests are prohibited from borrowing rare/limited items).
* **Penalty Thresholds:** Users with outstanding debt exceeding defined limits are automatically restricted from further transactions.
* **Automated Revocation:** Items not returned within their specific due dates are automatically flagged, and penalties are calculated before restoring item availability.

---
*Developed by İrem Eroğlu, Artificial Intelligence Engineering Student at Hacettepe University.*