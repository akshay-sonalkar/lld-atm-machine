# LLD: ATM Machine

## Problem Statement
Design an ATM that handles card insertion, PIN validation, transactions (withdraw/deposit/balance), and security (PIN block after 3 failures).

## Key Classes
| Class | Responsibility |
|-------|---------------|
| `ATM` | Context class, delegates to current state |
| `ATMState` | Interface for all states |
| `IdleState` | Waiting for card |
| `CardInsertedState` | Card in, awaiting PIN |
| `AuthenticatedState` | Authenticated, ready for transactions |
| `BankAccount` | Holds balance, validates PIN |

## Design Patterns Used
- **State** — ATM behavior changes based on current state
- **Strategy** — Transaction handling per type

## State Machine
```
Idle ──insertCard──> CardInserted ──correctPin──> Authenticated
  ^                      |                             |
  |                   ejectCard                    ejectCard
  └────────────────────────────────────────────────────┘
```

## How to Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.lld.atm.Main
```
