# Java Calculator Application

This is a simple calculator I made using core Java. It runs in the console and shows a menu where the user can choose an operation. It also handles errors like dividing a number by zero.

## What it can do
- Addition, subtraction, multiplication and division
- Modulus, power and square root
- Shows the menu again and again until the user chooses exit
- Checks the input, so if the user types a letter instead of a number, it asks again
- Shows a proper error message for division by zero, modulus by zero and square root of a negative number

## What I practiced in this project
- Core Java: methods, if-else and switch
- Taking user input using Scanner
- Exception handling using try-catch, throw, ArithmeticException and InputMismatchException

## Project Structure
```
java-calculator/
├── src/
│   ├── Calculator.java   # all the calculation methods
│   └── Main.java         # menu, taking input and handling errors
├── .gitignore
└── README.md
```

## Requirements
- JDK 14 or higher (I used the new switch syntax with `->`)

## How to Run

### In VS Code
1. Install the "Extension Pack for Java" from the Extensions tab.
2. Open the `java-calculator` folder in VS Code.
3. Open `src/Main.java` and click the Run button above `main` (or press F5).
4. Type the inputs in the terminal.

### In the terminal
```bash
cd java-calculator
javac -d bin src/*.java
java -cp bin Main
```

## Sample Output
```
=================================
      JAVA CALCULATOR
=================================

----------- MENU -----------
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
5. Modulus (%)
6. Power (^)
7. Square Root
0. Exit
----------------------------
Enter your choice: 4
Enter first number: 10
Enter second number: 0
Error: Division by zero is not allowed.
```