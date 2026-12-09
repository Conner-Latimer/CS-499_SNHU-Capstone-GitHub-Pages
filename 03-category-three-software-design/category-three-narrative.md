# Databases: Hardened MongoDB & Docker Architecture (CS 340)

[← Back to ePortfolio Home](../README.md)

---

## Artifact Overview
The artifact I selected for the Databases category is a client/server data dashboard application originally developed in **CS 340: Advanced Programming Concepts** at Southern New Hampshire University. Composed of a Python database module (`CRUD_Python_Module.py`) and an interactive Jupyter-Dash web frontend (`ProjectTwoDashboard.ipynb`), the application connects to a MongoDB database containing hundreds—if not thousands—of rescue animal records from the Austin Animal Center (AAC). 

The core purpose of the artifact is to allow shelter operations to dynamically filter, inspect, visualize, and map animal profiles based on specific rescue criteria, such as the animal's age, breed, sex, and outcome status. This is the same baseline project enhanced in Category Two, with this phase focusing on the underlying database infrastructure, security, and fault tolerance.

---

## Justification for Inclusion & Database Improvements
I selected this artifact for my ePortfolio because it demonstrates my ability to transition a fragile, sandbox-bound database script into a secure, production-ready backend data pipeline. 

During my initial code review, I identified several severe architectural and security flaws in the baseline implementation: plaintext database credentials were hardcoded directly inside the `AnimalShelter` class constructor and the `.ipynb` notebook; a variable naming bug caused a runtime error inside the `update()` method; empty delete queries could accidentally wipe the entire database collection; database errors were printed loosely to the console rather than logged; and the frontend map callback relied on brittle positional column indices (`dff.iloc[row, 13]`) that would break if the database schema ever changed—a problem I recognized when I first built the project in CS 340, and was finally able to solve using the engineering skills I have developed since.

To showcase my skills in backend database engineering and defensive software development, I implemented the following enhancements:
* **Containerized Deployment & Credential Abstraction (`docker-compose.yml` & `.env.example`):** I detached the database from SNHU’s virtual cloud sandbox by configuring a localized Docker Compose deployment for MongoDB 7.0. I stripped all plaintext passwords from the Python codebase, refactoring `AnimalShelter` to load connection parameters dynamically via `os.getenv()` environment variables.
* **Schema Validation & NoSQL Injection Protection:** I wrote a `_validate_document_schema` helper method to verify required fields (`animal_id`, `name`, `animal_type`, `breed`) before inserting records and block any top-level `$` operator keys that could be used for NoSQL injection. I also implemented a security guard in `delete()` that blocks empty query dictionaries to prevent accidental collection wipes.
* **Multi-Tier Exception Trapping & Audit Logging (`db_audit.log`):** I enforced a strict three-second connection timeout (`serverSelectionTimeoutMS=3000`) so offline or unresponsive servers fail fast rather than hanging the application, and wrapped all CRUD operations in `try-except` blocks that write structured, timestamped audit logs (`[INFO]`, `[WARNING]`, `[CRITICAL]`) to `db_audit.log`.
* **Bug Resolution & Schema-Resilient Lookups:** I resolved the `NameError` typo in `update()` and refactored the `update_map` callback in `ProjectTwoDashboard.ipynb` to extract latitude, longitude, breed, and animal names using explicit string key lookups (`.get('location_lat')`) with row-boundary checks instead of relying on hardcoded column numbers.

---

## Course Outcomes Alignment
This enhancement successfully met both course outcomes I targeted in my Module One enhancement plan, completing my overall outcome-coverage plan with no major adjustments needed:

* **Course Outcome 4 (Innovative Techniques and Tools):** Achieved by containerizing the MongoDB database infrastructure with Docker Compose, implementing structured Python `logging` audit trails via `db_audit.log`, and refactoring data access patterns into a more modular and resilient backend API.
* **Course Outcome 5 (Security Mindset):** Achieved by eliminating exposed plaintext credentials in both the `.ipynb` and `.py` files, adding schema validation to block NoSQL `$` operator injections, and adding a guard in `delete()` to prevent unguarded wildcard deletions. I also enforced connection timeouts and replaced brittle positional DataFrame lookups with defensive string key checks.

---

## Reflection on the Enhancement Process
Enhancing this database artifact reinforced that production database engineering is centered on anticipating failure modes, protecting data integrity, and securing access boundaries rather than assuming ideal network conditions. Writing specific exception handlers (such as granular `try-except` blocks) and verifying how the system responds to authentication rejections and offline states taught me how to design backend services that fail gracefully without crashing client interfaces or causing unwanted user disruptions.

During implementation and verification, I encountered several practical environment and dependency challenges:
* **Local Environment & Application Control Troubleshooting:** Configuring my local Windows Python environment triggered Windows Application Control policies (`os error 4551`) on newly generated virtual environment executable shims, requiring me to troubleshoot interpreter paths and isolate package dependencies cleanly. Resolving this took multiple troubleshooting iterations, ultimately updating and running the Python environment cleanly within Visual Studio Code.
* **Framework Migration & Fault-Tolerance Testing:** Updating the legacy `JupyterDash` framework to modern `Dash` and verifying that authentication rejections properly triggered `db_audit.log` entries without hanging the execution kernel tested my debugging skills.

Working through these issues strengthened my confidence in managing full-stack environments, securing NoSQL data layers, and verifying fault tolerance through systematic testing.

---

### View the Code
* [View Original CS 340 Source Files](./01-original/)
* [View Enhanced Database, Docker, & Dashboard Files](./02-enhanced/)
