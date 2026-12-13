# Conner Latimer — Computer Science ePortfolio

Welcome to my Computer Science Capstone ePortfolio. This site showcases my technical growth, software engineering projects, and capstone enhancements completed during my Bachelor of Science in Computer Science program at Southern New Hampshire University.

**Core Technologies:** Java • Python • C++ • SQLite • MongoDB • Docker • JUnit & Mockito • Dash/Plotly • Git/GitHub

---

## Professional Self-Assessment

### Program Journey, Goals, and Employability
Completing my Bachelor of Science in Computer Science at Southern New Hampshire University—and synthesizing that work into this ePortfolio—has transformed how I approach software development. Early in my studies, my primary focus was simply getting code to compile and pass functional requirements. Through progressive coursework in systems analysis, software testing, mobile architecture, and full-stack development, my mindset evolved toward engineering resilient, maintainable, and secure systems built for real-world production environments.

My career goal is to enter the technology industry as a **Full-Stack Software Engineer** or **Backend Systems Developer**. Developing this portfolio prepared me for that role by challenging me to critically audit my earlier academic prototypes, identify hidden architectural and security flaws, and refactor them using industry-standard design patterns. Rather than simply listing technical skills on a resume, this ePortfolio provides tangible, quantifiable proof of my ability to modernize legacy codebases, optimize runtime performance, and safeguard backend data pipelines. Originally I simply wished to be a computer scientist without much thought on what exactly it was I wanted to do in the field, but as I took the various different courses available at SNHU, I came to realize that trying to focus more on how the systems interacted with each other and how secure and maintainable they could be, was something I had a lot of interest in causing me to focus more of my time and efforts in learning more about these concepts to better deploy and use them once I entered the career field

### Core Computer Science Competencies
Across my Computer Science program—both inside and outside the artifacts featured in this portfolio—I have developed a well-rounded engineering foundation across five key pillars:

* **Collaborating in a Team Environment:** Modern software is built collaboratively, requiring clear boundaries, shared conventions, and disciplined version control. Outside of my capstone artifacts, my coursework in **CS 250 (Software Development Lifecycle)** and **CS 320 (Software Testing, Automation, and Quality Assurance)** trained me to operate within Agile Scrum workflows—participating in sprint planning, writing user stories, conducting peer code reviews, and managing Git branches so multiple developers can contribute simultaneously without introducing regressions.
* **Communicating with Stakeholders:** Strong engineering requires translating technical constraints and trade-offs into clear, actionable language for both technical peers and non-technical stakeholders. Throughout my **CS 255 (System Analysis and Design)** coursework and my capstone code review screencast, I practiced gathering business requirements, creating UML diagrams and system architecture blueprints, and presenting technical decisions clearly so decision-makers understand the business value behind architectural changes.
* **Data Structures and Algorithms:** Selecting the right data structure and evaluating time-space complexity trade-offs are critical to building responsive applications. In **CS 300 (Data Structures and Algorithms: Analysis and Design)**, I implemented hash tables, binary search trees, and graph traversal algorithms in C++ to compare lookup and sorting efficiencies across large datasets. That foundation directly informs how I evaluate Big-O complexity (O(N log N) vs. O(N^2)), manage recursion stack limits, and use empirical telemetry to verify that software scales efficiently under heavy workloads.
* **Software Engineering and Database Design:** Maintainable applications depend on clean separation of concerns and reliable data persistence. Across my systems and full-stack courses, I have worked with both relational (SQL/SQLite) and non-relational (MongoDB) databases, applying design patterns like **Model-View-ViewModel (MVVM)** and the **Repository pattern** to isolate business logic from user interfaces. Combined with automated unit testing (**JUnit** and **Mockito**) and containerization (**Docker**), I focus on building modular architectures that are easy to test, deploy, and extend.
* **Security Mindset:** Security must be engineered into every layer of an application from the start rather than added as an afterthought. Through coursework in **CS 305 (Software Security)** and defensive coding labs, I learned to think adversarially—identifying vulnerabilities such as hardcoded credentials, unvalidated user inputs, SQL/NoSQL injections, and exposed error stack traces. I consistently apply input sanitation, environment-based secret management, strict schema validation, and structured audit logging to protect data integrity and user privacy.

### How My Portfolio Artifacts Fit Together
The three enhanced artifacts presented in this ePortfolio work together to demonstrate end-to-end, full-stack engineering capability across mobile frontends, Python middleware, and containerized database infrastructure:

1. **Software Design and Engineering — Android Mobile Inventory App (CS 360):** Showcases frontend and mobile architecture skills. I dismantled a tightly coupled Java/SQLite prototype and refactored it into a decoupled **MVVM and Repository** architecture with reactive `LiveData` streams, strict form-input boundary guards, and automated **JUnit/Mockito** unit tests.
2. **Algorithms and Data Structures — Custom Multi-Key Quick Sort Middleware (CS 340):** Showcases backend algorithmic problem-solving and performance optimization. I engineered a standalone, recursive **Multi-Key Quick Sort** engine (`sorting_algorithms.py`) in Python memory to offload sorting tasks from the database cluster, sorting 1,500 records in **8.88 ms** compared to **515.64 ms** for an $O(N^2)$ Bubble Sort baseline—a 58x performance improvement.
3. **Databases — Hardened MongoDB & Docker Architecture (CS 340):** Showcases secure backend data engineering and infrastructure management. Building on the same client/server dashboard, I containerized MongoDB 7.0 with **Docker Compose**, removed plaintext credentials in favor of environment variables, added schema validation and NoSQL `$` injection guards, implemented structured exception logging (`db_audit.log`), and replaced fragile positional DataFrame lookups with safe string key checks.

Together, these artifacts reflect my growth as a computer scientist and demonstrate my readiness to design, test, optimize, and secure complex software systems in a professional engineering role.

---

## Informal Code Review Screencast

Watch my comprehensive code review walking through the original baseline architectures, security vulnerabilities, algorithmic bottlenecks, and enhancement plans across all three capstone categories:

* **[Watch the CS 499 Code Review Video](https://nam02.safelinks.protection.outlook.com/?url=https%3A%2F%2Fyoutu.be%2Fh1nilusuZc8%3Fsi%3DJpuIWslnf26QGboJ&data=05%7C02%7Cconner.latimer%40snhu.edu%7C6da7a42700dd4bbd5ad308df56379ea8%7C2baef15bb8de423f9d8a46f3686d8848%7C0%7C0%7C639324469028023343%7CUnknown%7CTWFpbGZsb3d8eyJFbXB0eU1hcGkiOnRydWUsIlYiOiIwLjAuMDAwMCIsIlAiOiJXaW4zMiIsIkFOIjoiTWFpbCIsIldUIjoyfQ%3D%3D%7C0%7C%7C%7C&sdata=Z8sJt2mpSWUXlz15PtQG6CXMDupzVn1rB6Ciht77deQ%3D&reserved=0)**

---

## Capstone Artifacts & Enhancements

### 1. Software Design and Engineering — Android Mobile Inventory App (CS 360)
* **Summary:** Refactored a tightly coupled Android inventory tracking application into a scalable **Model-View-ViewModel (MVVM)** and **Repository** architecture with reactive `LiveData` observers, defensive form validation guards, and automated **JUnit/Mockito** unit tests.
* **Explore:**
  * [Read the Software Design & Engineering Narrative](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/blob/main/01-category-one-software-design/category-one-narrative.md)
  * [View Original CS 360 Code](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/tree/main/01-category-one-software-design/01-original/MyCS360ApplicationConnerLatimer)
  * [View Enhanced MVVM & Test Code](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/tree/main/01-category-one-software-design/02-enhanced/MyCS360ApplicationConnerLatimer)

### 2. Algorithms and Data Structures — Custom Multi-Key Quick Sort Middleware (CS 340)
* **Summary:** Engineered a standalone, recursive **Multi-Key Quick Sort** algorithm (`sorting_algorithms.py`) in Python memory to offload sorting tasks from MongoDB, complete with safe type-coercion comparators and empirical O(N log N) vs. O(N^2) performance benchmarking.
* **Explore:**
  * [Read the Algorithms & Data Structures Narrative](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/blob/main/02-category-two-software-design/category-two-narrative.md)
  * [View Original CS 340 Code](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/tree/main/02-category-two-software-design/01-original)
  * [View Enhanced Sorting Engine & Dashboard](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/tree/main/02-category-two-software-design/02-enhanced/CS340%20Final%20Project%20for%20CS499/CS340%20Module%207%20Project%20Two)


### 3. Databases — Hardened MongoDB & Docker Architecture (CS 340)
* **Summary:** Migrated a sandbox-bound NoSQL database into a containerized **Docker Compose** deployment, eliminated plaintext credentials using environment variables, added schema validation and NoSQL `$` injection guards, implemented structured audit logging (`db_audit.log`), and replaced fragile positional DataFrame lookups with safe string keys.
* **Explore:**
  * [Read the Databases Narrative](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/blob/main/03-category-three-software-design/category-three-narrative.md)
  * [View Original CS 340 Code](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/tree/main/03-category-three-software-design/01-original)
  * [View Enhanced Hardened Database & Docker Files](https://github.com/Conner-Latimer/CS-499_SNHU-Capstone-GitHub-Pages/tree/main/03-category-three-software-design/02-enhanced/CS340%20Final%20Project%20for%20CS499/CS340%20Module%207%20Project%20Two)
