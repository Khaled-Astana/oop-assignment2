# OOP Assignment 2: Data Abstraction

**Student:** Khaled R. M. Elhobe
**Student ID:** 263272
**Course:** CS 2155 Object-Oriented Programming (Java)
**Variant:** 2 (Bank)

## Class hierarchy
```
Object
 └── BankAccount
      ├── SavingsAccount
      │    └── StudentSavingsAccount
      └── CheckingAccount

BankAccount ◆── Card       (composition)
BankAccount ◇── Customer   (aggregation)
```

## Classes
| Class | Role | Own fields | Main methods |
|---|---|---|---|
| `BankAccount` | Superclass | `nextId` (static), `id`, `balance`, `owner`, `card` | `deposit()`, `withdraw()`, `monthlyFee()`, `applyMonthlyFee()`, `checkPin()`, `changeBalance()` (protected) |
| `SavingsAccount` | Subclass of BankAccount | `interestRate` | `addInterest()` |
| `CheckingAccount` | Subclass of BankAccount | `overdraftLimit` | `isOverdrawn()` |
| `StudentSavingsAccount` | Indirect subclass (extends SavingsAccount) | none | inherits everything |
| `Card` | Part of BankAccount | `cardNumber`, `pin`, `blocked` | `checkPin()`, `block()`, `unblock()`, `getMaskedNumber()` |
| `Customer` | Shared object | `name`, `phone` | `getName()`, `getPhone()`, `setPhone()` |
| `Main` | Demo of all features | | |

## Overridden methods
| Method | BankAccount | SavingsAccount | CheckingAccount | StudentSavingsAccount |
|---|---|---|---|---|
| `monthlyFee()` | 2.0 | 1.0 | 5.0 | 0.0 |
| `withdraw()` | no overdraft | limit 1000, then `super.withdraw()` | allows overdraft (replaces parent) | limit 300, then `super.withdraw()` |
| `toString()` | all fields | `super.toString()` + interest | `super.toString()` + overdraft | inherited |

## Design
- **Inheritance (is-a):** A SavingsAccount is a BankAccount. A StudentSavingsAccount is a SavingsAccount.
- **Composition (owns):** BankAccount creates its own Card with `new` inside the constructor. The Card is `private final` and there is no `getCard()`.
- **Aggregation (shared):** A Customer is created in Main and passed to the constructor. One Customer can own several accounts. A change to the Customer is seen by all of them.
- **Encapsulation:** All fields are `private`. The balance changes only through `deposit()`, `withdraw()` and the protected `changeBalance()`. The PIN is never shown.
- **Protected:** `changeBalance()` is protected, so subclasses can change the balance, but Main cannot.

## Validation
| Rule | Exception message |
|---|---|
| Owner is not null | Owner cannot be null |
| Balance is not negative | Balance cannot be negative |
| Card number has 16 digits | Card must be 16 digits |
| PIN has 4 digits (1000–9999) | PIN must be 4 digits |
| Interest rate is in (0, 20] | Interest rate must be between 0 and 20 |
| Overdraft limit is in [0, 1000] | Overdraft limit must be between 0 and 1000 |
| Deposit and withdraw amounts are positive | Deposit / Amount must be positive |

All invalid values throw `IllegalArgumentException`.

## How to run
1. Open the project in IntelliJ IDEA (JDK 21 or newer).
2. Run `Main.java` to see the demo.

## AI disclosure
I used Claude (AI) to explain OOP concepts and to review my code step by step.
I wrote and tested the code myself, and I can explain every line.

## UML
![UML Class Diagram](UML_Class_Diagram.png)

## Testing
Run `BankAccountTest.java`. It has 10 PASS/FAIL checks: overridden methods,
inherited methods, aggregation, composition, a boundary case and invalid values.