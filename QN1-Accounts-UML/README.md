# QN1-Accounts-UML

Java example project demonstrating a simple bank accounts model and UML-inspired structure.

## Description

This repository contains a small Java application modeling bank accounts, customers, and statements. It is structured to reflect typical object-oriented design and is suitable for study, demonstration, or classroom exercises.

## Key Classes

- `Account` — base account class
- `SavingsAccount` — savings account behavior
- `CurrentAccount` — current/checking account behavior
- `Customer` — customer information and association with accounts
- `Statement` — simple account statement model
- `Main` — small runner that demonstrates basic operations

You can view the sources in `src/main/java/com/bank/accounts/`:

- [Main.java](src/main/java/com/bank/accounts/Main.java#L1)
- [Account.java](src/main/java/com/bank/accounts/Account.java#L1)
- [SavingsAccount.java](src/main/java/com/bank/accounts/SavingsAccount.java#L1)
- [CurrentAccount.java](src/main/java/com/bank/accounts/CurrentAccount.java#L1)
- [Customer.java](src/main/java/com/bank/accounts/Customer.java#L1)
- [Statement.java](src/main/java/com/bank/accounts/Statement.java#L1)

## Requirements

- Java 8+ (project uses Maven; adjust Java version in `pom.xml` if needed)
- Maven 3.x

## Build

To compile the project run:

```bash
mvn clean compile
```

To build the packaged artifact (jar):

```bash
mvn package
```

## Run

Run the main class using Maven:

```bash
mvn exec:java -Dexec.mainClass="com.bank.accounts.Main"
```

Or run the compiled classes directly (after `mvn package`):

```bash
java -cp target/classes com.bank.accounts.Main
```

## Project Structure

Standard Maven layout:

- `src/main/java` — application sources
- `target` — build outputs
- `pom.xml` — Maven project descriptor

## Contributing

Contributions and fixes are welcome. Please fork the repository, make changes, and open a pull request.

## License

This repository does not include a license file. If you intend to share or publish the code, add a `LICENSE` file (for example MIT or Apache-2.0).

## Notes

If you'd like, I can:

- add a `LICENSE` file
- add unit tests
- improve `Main` to accept CLI args and demonstrate scenarios

---
Created automatically by assistant.
