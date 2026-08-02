# LogSentinel 🛡️

An extensible, OOP-driven log auditing system built in Java. LogSentinel acts as a "Smart Checkpoint" that automatically analyzes various types of system logs against dynamic auditing rules to detect anomalies, security breaches, and financial discrepancies.

## 🌟 Key Features

*   **Polymorphic Log Handling:** Seamlessly processes different log types (`SystemLog`, `TransactionLog`, `SecurityLog`) without complex `if-else` chains.
*   **Open/Closed Architecture:** Built with the Open/Closed Principle (OCP) in mind. New auditing rules can be added without modifying the core `LogAnalyzer` class.
*   **Immutable Records:** Log records are strictly encapsulated and immutable (using `private final` properties) to ensure historical data integrity.
*   **Real-time Analytics:** Generates automated statistics and flags using optimized data structures (`HashMap`).

## 🏗️ System Architecture

The project is structured into three main components:

1.  **Logs (The Data):**
    *   A parent `SystemLog` class with child classes representing specific domains (`TransactionLog`, `SecurityLog`). Each log encapsulates its own details.
2.  **Rules (The Inspectors):**
    *   An `AuditRules` interface implemented by specific domain rules (`FinancialRule`, `SecurityRule`, `SystemRule`).
3.  **LogAnalyzer (The Maestro):**
    *   The central engine that registers rules and iterates through incoming logs to generate comprehensive audit reports.

## 🚀 Example Output

```text
Audit Report for Log ID: LOG-1
Type: TransactionLog | Service: Payment
Details: Amount 60000 EGP - Status: FAILED
-----------------------------
Flags Triggered (1):
- High-Value Transaction Failure
-----------------------------
Status: Audited Successfully

... [Other Logs Evaluated] ...

--- Final System Statistics ---
DB Activity Detected : 1 Times
Immediate Security Breach : 1 Times
High-Value Transaction Failure : 1 Times
```

## 🛠️ Tech Stack
*   **Language:** Java
*   **Core Concepts:** Object-Oriented Programming (OOP), Polymorphism, Encapsulation, Clean Code.