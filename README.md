# QN1-Accounts-UML

Implementation of a community bank accounts module based on a UML class diagram.

## Structure

```
src/main/java/com/bank/accounts/
├── Statement.java          // Interface: generateStatement()
├── Account.java            // Abstract class with abstract withdraw()
├── SavingsAccount.java     // Extends Account, adds rate & addInterest()
├── CurrentAccount.java     // Extends Account, adds overdraft limit
├── Customer.java           // Aggregates Account objects, totalWorth()
└── Main.java               // Demo: create objects and test all features
```

## How to Run

```bash
# Compile
mvn compile

# Run demo
mvn exec:java -Dexec.mainClass="com.bank.accounts.Main"
# OR
java -cp target/classes com.bank.accounts.Main
```

## Key Features

- **Statement interface** — contract for generating account statements
- **SavingsAccount** — withdraw refused if balance < 0; `addInterest()` adds rate%
- **CurrentAccount** — withdraw allows negative balance down to `-overdraft`
- **Customer** — maintains list of accounts; `totalWorth()` sums all balances
- **Encapsulation** — all fields private/protected, controlled via public methods

## GitHub

Repository: `QN1-Accounts-UM
