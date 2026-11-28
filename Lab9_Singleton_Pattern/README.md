# Lab Task 09 – Creational Design Patterns: The Singleton Pattern

**University of Engineering and Technology, Abbottabad Campus**
**Course:** Software Construction | **Class:** 5th Semester Software Engineering
**Instructor:** Engr. Rizwan Shah | **Date:** 24 Nov 2026
**Student:** Muhammad Younas (24ABELT1000)

## Objective
Design centralized, memory-safe and thread-safe Singleton components that prevent duplicate resource allocation and keep shared state consistent across modules.

## Repository Structure
```
Task1_DatabaseConnection/   DatabaseConnectionManager, StudentPortal, FeeBillingService, AttendanceTracker, Main
Task2_PrintSpooler/         PrintSpooler, SoftwareLab1, NetworkingLab2, Main
Task3_RaceCondition/
├── naive/                  AuditLogger (no synchronization), Main  -> shows the race condition
└── fixed/                  AuditLogger (volatile + double-checked locking), Main
```

## Task Descriptions
1. **Centralized Database Connection Manager (Lazy Singleton):** `DatabaseConnectionManager` has a private constructor, a static counter of constructor executions and `executeQuery(moduleName, sql)`. Three modules (StudentPortal, FeeBillingService, AttendanceTracker) call `getInstance()`; `Main` prints each `System.identityHashCode()`, runs a query from each, and proves with `==` that only one object was created.
2. **Campus Print Spooler Queue (Shared State):** `PrintSpooler` is a Singleton wrapping a `Queue<String>` (`LinkedList`) with `addPrintJob`, `processNextJob` and `getPendingJobCount`. SoftwareLab1 submits two jobs and NetworkingLab2 submits one; all three are processed in FIFO order from the same shared queue.
3. **Race Conditions in Naive Singletons:** the naive `AuditLogger` (with `Thread.sleep(50)` before `new AuditLogger()`) is called by 5 threads and produces several distinct hash codes. The fixed version uses a `volatile` field and double-checked locking with `synchronized`, so all 5 threads get the same hash code.

## How to Run
Requires JDK 11+. From the repository root:

```bash
# Task 1
cd Task1_DatabaseConnection && javac *.java && java Main && cd ..

# Task 2
cd Task2_PrintSpooler && javac *.java && java Main && cd ..

# Task 3 - naive (shows multiple instances)
cd Task3_RaceCondition/naive && javac *.java && java Main && cd ../..

# Task 3 - fixed (single instance)
cd Task3_RaceCondition/fixed && javac *.java && java Main && cd ../..
```
