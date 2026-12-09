# Software Design and Engineering: Android Inventory Tracking App (CS 360)

[← Back to ePortfolio Home](../README.md)

---

## Artifact Overview
The selected artifact for the Software Design and Engineering category is a native Android mobile inventory tracking application originally developed in **CS 360: Mobile Architecture and Programming** during my coursework at Southern New Hampshire University. Built using Java in Android Studio, the application allows users to register local accounts, log in, and manage warehouse or personal inventory stock levels using a local SQLite database. 

Its main features include creating, viewing, incrementing, decrementing, and deleting inventory items. It also features an automated SMS notification system that alerts the user when an item's quantity reaches zero (and can be adjusted to trigger when stock drops below a specific threshold).

---

## Justification for Inclusion & Architectural Improvements
I chose this artifact for my ePortfolio because it provides a clear, tangible demonstration for potential employers of my ability to transform a functional, fragile student prototype into a scalable, production-grade software system. 

When I first built this artifact, the application suffered from severe tight coupling—monolithic `Activity` classes and UI adapters directly executed SQLite queries, looped through database cursors, and forced manual UI refreshes using context down-casting. On top of this, the application lacked defensive input validation and automated testing, providing only basic security without safety nets or exception handling to prevent crashes or potential attacks if published.

I improved this artifact across several key areas:
* **Decoupled MVVM & Repository Architecture:** I dismantled the monolithic structure and refactored the codebase into a clean **Model-View-ViewModel (MVVM)** design pattern paired with an intermediary Repository layer (`ItemRepository.java`). By isolating all SQLite data operations inside the repository and managing application state within lifecycle-aware ViewModels (`ItemViewModel.java` and `LoginViewModel.java`), the UI controllers (`MainActivity` and `ItemDatabaseActivity`) are now completely decoupled from backend data logic.
* **Reactive State Management (`LiveData`):** I replaced inefficient manual database polling with reactive `LiveData` streams. UI components now observe data changes automatically, which improves runtime performance and prevents memory leaks across screen rotations and lifecycle changes.
* **Defensive Input Validation:** To align with secure coding practices, I implemented strict data-sanitation filters and boundary checks inside `ItemViewModel.java`. Before any data reaches the SQLite layer, the system trims whitespace, enforces character limits on input fields, blocks negative integers, and traps `NumberFormatException` errors to prevent runtime crashes in the database or UI.
* **Automated Unit Testing Suite:** I introduced an automated unit testing suite in `ItemViewModelTest.java` utilizing **JUnit** and **Mockito** to programmatically validate business rules, proving that blank names and negative quantities are intercepted before causing data corruption or injection issues.

---

## Course Outcomes Alignment
This enhancement successfully met both course outcomes I planned to target in Module One, with no changes required to my overall outcome-coverage plan:

* **Course Outcome 4 (Innovative Techniques and Tools):** Achieved by implementing modern Android Jetpack architecture components (`ViewModel` and `LiveData`), applying the Repository design pattern, and integrating industry-standard unit testing frameworks (**JUnit** and **Mockito**) to deliver a maintainable, professional-quality software solution.
* **Course Outcome 5 (Security Mindset):** Achieved by identifying unvalidated user input vectors in the original codebase and engineering defensive boundary checks and exception-trapping guards that mitigate design flaws and protect application stability.

---

## Reflection on the Enhancement Process
While modifying and refactoring this artifact, I realized how critical a clean separation of concerns is to long-term software maintainability and stability. Breaking apart tightly coupled code required significant pre-planning—taking me about two days to carefully sift through the codebase to map out what needed to change—and taught me how state transitions (such as triggering an SMS alert when stock hits zero) can communicate seamlessly from a background `ViewModel` to a foreground `Activity` without holding direct references to the UI context.

During implementation, I encountered several practical engineering challenges:
* **Build Configuration & Dependency Management:** Integrating the JUnit and Mockito testing libraries required troubleshooting modern Gradle Version Catalogs (`libs.versions.toml`) and Kotlin DSL dependency syntax rules in Android Studio. When I first implemented the test folder, I ran into several `Cannot resolve symbol` errors that required systematically debugging my build configurations.
* **Aligning Test Assertions with Defensive Logic:** When running my initial unit tests, I encountered a `ComparisonFailure` error because my test assertion expected a generic formatting error string while my newly written defensive code correctly trapped the negative number and returned a specific negative-volume boundary message. Resolving this reinforced how to align automated test assertions with defensive business rules.
* **Legacy Naming & Navigation Wiring:** Because of the time gap between first completing CS 360 and revisiting it for this capstone, I had to carefully reconcile older naming conventions and re-wire UI transitions—such as connecting the sign-up activity back to the login screen so clicking sign-up wouldn't throw navigation errors.

Working through these challenges strengthened my confidence and skills in refactoring legacy codebases and validating software reliability through automated testing.

---

### View the Code
* [View Original CS 360 Source Files](./01-original/)
* [View Enhanced MVVM & Test Source Files](./02-enhanced/)
