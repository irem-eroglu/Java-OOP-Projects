# Zoo Management System

A Java-based simulation of a zoo ecosystem focusing on resource management, role-based access control, and dynamic biological scaling. 

> **Academic Disclaimer:** This project was developed as part of the BBM104 Introduction to Programming Laboratory II course at Hacettepe University. The core requirements and exception scenarios were defined by the curriculum. The object-oriented architecture, abstraction layers, and custom error-handling mechanisms were developed entirely by me.

## Technical Environment
* **Language:** Java 8 (Oracle)
* **Paradigm:** Strict Object-Oriented Programming (OOP)
* **Core Principles:** Abstraction, Polymorphism, Custom Exception Handling.

## Implementation Details & Logic

This system models complex interactions between zoo personnel, visitors, animals, and food inventories, prioritizing secure and scalable code architecture.

* **Abstraction & Polymorphism:** Designed an abstract `Animals` base class that enforces a contract for biological operations. The `calculateMealSizes()` method is polymorphically overridden by concrete subclasses (Lion, Elephant, Penguin, Chimpanzee) to calculate dynamic meal requirements based on age deviations from a species-specific baseline.
* **Custom Exception Handling:** Engineered a centralized `ZooExceptions` architecture to handle specific business logic violations cleanly. Custom exceptions such as `NotEnoughFoodException`, `UnauthorizedFeedingException`, and `PersonNotFoundException` ensure system stability and provide precise debugging context.
* **Efficient Relational Storage:** Utilized Java `HashMap` collections extensively across manager classes (`AnimalManagement`, `ZooManagement`, `Foods`) to achieve O(1) time complexity for entity lookups and inventory updates.
* **Polymorphic Workflows:** Developed unified interfaces where a single execution flow can handle different animal care routines (e.g., habitat cleaning tasks specific to species) dynamically at runtime.

## Business Rules Enforced
* **Role-Based Security:** The system restricts sensitive operations. For instance, attempts by "Visitors" to feed animals are intercepted and blocked via custom runtime exceptions.
* **Resource Constraints:** Inventory logic proactively prevents feeding operations if the requested food type falls below the required threshold, preserving inventory integrity.
* **Dynamic Scaling:** Animal consumption metrics are not static; the system dynamically adjusts food depletion rates based on the real-time age and metabolic constants of the specific animal instance.

## Execution

The system parses initial states and operational commands from external text files:

```bash
javac Main.java
java Main animals.txt people.txt foods.txt commands.txt output.txt