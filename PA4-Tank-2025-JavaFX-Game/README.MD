# Tank 2025: JavaFX Arcade Shooter

A 2D top-down arcade tank simulation developed using JavaFX. The system features real-time rendering, custom physics collision logic, dynamic entity management, and tile-based environment generation.

> **Academic Disclaimer:** This project was developed as part of my university coursework. While the fundamental game mechanics were defined by the curriculum, the object-oriented architecture, custom collision detection algorithms, state management, and memory-efficient rendering pipelines were developed entirely by me.

## Technical Environment
* **Language:** Java 8+ 
* **Framework:** JavaFX (GraphicsContext, Canvas API)
* **Paradigm:** Strict Object-Oriented Programming (OOP)
* **Core Principles:** Abstract Classes, Inheritance, Event-Driven Programming, and Real-Time Loop Processing.

## Implementation Details & Logic

This system operates on an immediate-mode rendering paradigm, managing concurrent entity updates and state changes without relying on a third-party physics engine.

* **Polymorphic Entity Design:** Engineered an abstract `Tank` base class to establish a unified contract for positional data and directional states. The `PlayerTank` and `EnemyTank` subclasses inherit and override core mechanics such as movement and firing behaviors, allowing for flexible polymorphic entity management.
* **Real-Time Game Loop & Concurrency:** Utilized JavaFX `AnimationTimer` to create a continuous processing loop running at native frame rates. Asynchronous entity spawning is handled via `PauseTransition` and `Timeline` nodes, dynamically injecting new enemy instances into the game state at fixed intervals without blocking the main rendering thread.
* **Memory-Efficient 2D Map Parsing:** Implemented a lightweight spatial representation of the battlefield using a 2D `char` array. The `MapInformation` class parses this matrix to generate static collision boundaries in O(N*M) time complexity during the rendering phase.
* **Custom Collision Architecture:** Developed a proprietary AABB (Axis-Aligned Bounding Box) collision detection system. The `Bullet` and `Game` classes continuously calculate spatial intersections between dynamic projectiles, moving tanks, and static wall tiles, successfully handling memory cleanup (`Iterator.remove()`) upon destruction to prevent memory leaks.

## Business Rules & Game Mechanics
* **State Management:** The infrastructure rigorously manages execution states (`RUNNING`, `PAUSED`, `STOPPED`), isolating user inputs and rendering logic to prevent ghost inputs during pauses.
* **Autonomous AI Behavior:** Enemy entities utilize a randomized heuristic for movement and direction changes, evaluating wall checks and tank overlap checks before committing to a coordinate transformation.
* **Action Cooldowns:** Weapon firing mechanisms are restricted by millisecond-precision timestamps (`System.currentTimeMillis()`), enforcing a strict rate limit on both player and enemy projectile instantiation.

## Execution

The project requires the JavaFX library to be properly configured in your environment. Compile and execute the application via the primary entry point:

**If running directly via IDE (IntelliJ IDEA / Eclipse):**
Ensure the JavaFX SDK is added to the module path and the appropriate VM options are configured. Execute the `Main` class.

**Command Line Execution (requires JavaFX SDK):**
`bash
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.graphics Main.java
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.graphics Main
`