# Basic Banking System

This is a console banking program made in core Java. The user can create accounts, deposit and withdraw money, transfer money, check the balance and see the transaction history. There are two types of accounts, Savings and Current, which are made using inheritance.

## What it can do
- Create a Savings or a Current account (account numbers are given automatically from 1001)
- Deposit money
- Withdraw money
- Check the balance
- See the transaction history (date and time, description, amount and balance after each transaction)
- Transfer money from one account to another
- Shows proper error messages for wrong input, unknown accounts and low balance

## Account rules
- **Savings account:** must always keep a minimum balance of Rs. 500, so the opening deposit also has to be at least Rs. 500
- **Current account:** can go below zero up to an overdraft limit of Rs. 5000

## What I practiced in this task
- Object-oriented programming: classes, objects, inheritance, abstract class, method overriding
- Exception handling: a custom exception (`InsufficientFundsException`), `IllegalArgumentException`, `try-catch`
- Taking user input using Scanner and checking it
- `ArrayList` to store the accounts and the transactions

## How the classes are divided
- `Account` - abstract parent class with the common details, deposit and withdraw
- `SavingsAccount` and `CurrentAccount` - child classes with their own rules
- `Transaction` - stores one transaction
- `InsufficientFundsException` - our own exception class
- `Bank` - keeps the list of accounts, creates accounts and does transfers
- `Main` - menu, input and error messages

## Project Structure
```
task-6-banking-system/
├── src/
│   ├── Account.java
│   ├── SavingsAccount.java
│   ├── CurrentAccount.java
│   ├── Transaction.java
│   ├── InsufficientFundsException.java
│   ├── Bank.java
│   └── Main.java
└── README.md
```

## How to Run

### In VS Code
1. Open the `task-6-banking-system` folder in VS Code.
2. Open `src/Main.java` and click the Run button above `main` (or press F5).
3. Type the inputs in the terminal.

### In the terminal
```bash
cd task-6-banking-system
javac -d bin src/*.java
java -cp bin Main
```

## Sample Output
```
Enter your choice: 1
Enter the account holder's name: Asha
Choose the account type: 1
Enter the opening deposit: 2000
Account created successfully!
Your account number is 1001

Enter your choice: 3
Enter the account number: 1001
Enter the amount to withdraw: 1800
Error: Insufficient funds. Your Savings account cannot go below Rs. 500.00. Current balance: Rs. 2000.00

Enter your choice: 5
Enter the account number: 1001

Transaction history for account 1001 (Asha)
Date & Time          Description            Amount        Balance
-------------------------------------------------------------------------
02-12-2026 10:43:26  Account opened         +2000.00      2000.00
02-12-2026 10:43:27  Transfer to 1002       -300.00       1700.00
```
