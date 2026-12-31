# OOP Assignment 2: Data Abstraction

**Student:** Khaled R. M. Elhobe
**Student ID:** 263272
**Course:** CS 2155 Object-Oriented Programming (Java)
**Variant:** 2 (Bank)


## Classes
| Class | Role |
|---|---|
| `BankAccount` | Superclass |
| `SavingsAccount` | Subclass of BankAccount |
| `CheckingAccount` | Subclass of BankAccount |
| `StudentSavingsAccount` | Indirect subclass (extends SavingsAccount) |
| `Card` | Part of BankAccount (composition) |
| `Customer` | Shared object (aggregation) |
| `Main` | Demo of all features |


## Relationships
- **Inheritance:** SavingsAccount and CheckingAccount extend BankAccount. StudentSavingsAccount extends SavingsAccount.
- **Composition:** BankAccount creates its own Card inside the constructor. The Card is private and never given out.
- **Aggregation:** A Customer is created outside and passed to the account. One Customer can own two accounts.

## How to run
1. Open the project in IntelliJ IDEA (JDK 21+).
2. Run `Main.java` for the demo.
3. Run the test class to see PASS/FAIL results.

## AI disclosure
I used Claude (AI) to explain OOP concepts and to review my code step by step.
I wrote and tested the code myself, and I can explain every line.