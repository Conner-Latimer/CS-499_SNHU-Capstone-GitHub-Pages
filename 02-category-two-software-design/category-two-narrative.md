# Algorithms and Data Structures: Custom Multi-Key Quick Sort Middleware (CS 340)

[← Back to ePortfolio Home](../README.md)

---

## Artifact Overview
The artifact I selected for the Algorithms and Data Structures category is a client/server data dashboard application originally developed in **CS 340: Advanced Programming Concepts** at Southern New Hampshire University. Composed of a Python database module (`CRUD_Python_Module.py`) and an interactive Jupyter-Dash web frontend (`ProjectTwoDashboard.ipynb`), the application connects to a MongoDB database containing hundreds—if not thousands—of rescue animal records from the Austin Animal Center (AAC). 

The core purpose of the artifact is to allow shelter operations to dynamically filter, inspect, visualize, and map animal profiles based on specific rescue criteria, such as the animal's age, breed, sex, and outcome status.

---

## Justification for Inclusion & Algorithmic Improvements
I included this artifact in my ePortfolio to showcase my ability to design custom, memory-efficient data processing algorithms and evaluate computational trade-offs in a distributed system. 

In its original implementation, the dashboard relied completely on built-in database query functions and frontend UI shortcuts to organize records. Delegating sorting tasks directly to the database cluster created a significant architectural bottleneck under heavy concurrent user traffic—spiking server CPU usage and slowing query throughput. Back when I first took the course on my personal laptop, that high CPU load would frequently cause the frontend to lag and stall when switching between query filters and database pages.

To solve these limitations and demonstrate algorithmic mastery, I engineered three targeted enhancements:
* **Custom Recursive Multi-Key Quick Sort (`sorting_algorithms.py`):** I built a standalone `AnimalSorter` class from scratch that implements a recursive Quick Sort algorithm in Python memory. Instead of relying on database-level sorting, the middleware fetches unpacked JSON records and recursively partitions them across multiple attributes—sorting alphabetically by a primary key (`breed`) and resolving ties sequentially using a secondary numeric key (`age_upon_outcome_in_weeks`).
* **Safe Type-Coercion & Defensive Key Lookups:** Because NoSQL document stores can contain inconsistent or missing fields, I designed a custom `_compare_records` comparator method using `.get()` fallbacks and `try-except` type conversion blocks to safely evaluate mixed string and floating-point values without throwing runtime `KeyError` or `TypeError` exceptions.
* **Empirical Time-Complexity Benchmarking:** I integrated high-resolution telemetry using Python’s `time.perf_counter()` directly into the sorting pipeline and built a `run_benchmark` suite. Across a 1,500-record dataset, my custom **$O(N \log N)$** Multi-Key Quick Sort executed in **8.8793 ms** compared to **515.6370 ms** for a baseline **$O(N^2)$** Bubble Sort—demonstrating a **58.1x speedup** and proving measurable efficiency gains on larger datasets.


---

## Course Outcomes Alignment
This enhancement successfully achieved the course outcome targeted in my Module One enhancement plan, with no updates needed to my outcome-coverage plan:

* **Course Outcome 3 (Algorithmic Principles and Design Trade-Offs):** Achieved by designing and implementing a recursive divide-and-conquer sorting algorithm from scratch, evaluating time and space complexity trade-offs ($O(N \log N)$ average time complexity and $O(\log N)$ call-stack space), and shifting computational load from the database engine to the application middleware layer.

---

## Reflection on the Enhancement Process
Enhancing this artifact deepened my understanding of how theoretical Big-O complexity translates into real-world system responsiveness. During my earlier coursework at SNHU, calculating Big-O notation was an area I actively worked to improve, so building and benchmarking an algorithm from scratch gave me practical, hands-on reinforcement. Writing a multi-key sorting algorithm for unstructured JSON dictionaries—rather than simple integer arrays—required careful handling of edge cases, such as ensuring case-insensitive string comparisons and safely managing missing document keys during tie-breaker evaluations.

During development, I worked through two main technical challenges:
* **Recursion Limits & Reference Mutations:** Passing raw lists directly into an in-place recursive sort risked altering original reference states across dashboard callbacks, while sorting large clusters of identical breeds risked hitting Python’s default recursion depth. I resolved these issues by executing Quick Sort on a shallow copy of the fetched records and isolating the sorting logic inside a dedicated module (`sorting_algorithms.py`).
* **Environment Migration & Asset Fallbacks:** When I originally built this project, it ran inside a university-supplied cloud environment (Codio/Jupyter) where assets and dependencies were pre-configured. Porting the codebase to a standalone local environment required refactoring legacy paths and wrapping external asset loaders—such as the scenario's `.png` logo file—in `try-except` blocks so missing media wouldn't halt execution of the notebook cells.

Overall, this process strengthened my ability to write clean, modular algorithmic utilities and validate their performance using empirical runtime telemetry.

---

### View the Code
* [View Original CS 340 Source Files](./01-original/)
* [View Enhanced Sorting Engine & Dashboard Files](./02-enhanced/)
