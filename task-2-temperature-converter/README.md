# Temperature Converter

This is a console program made in core Java. It converts a temperature between Celsius, Fahrenheit and Kelvin. The user can choose the input scale and the output scale.

## What it can do
- Celsius to Fahrenheit and Fahrenheit to Celsius
- Kelvin is also added (Celsius, Fahrenheit and Kelvin in any combination)
- User chooses both the input scale and the output scale
- Shows the result with 2 decimal places
- Checks the input, so wrong input like letters is asked again
- Does not allow temperatures below absolute zero
- Can convert again and again until the user types `n`

## Formulas used
- Celsius to Fahrenheit: `F = (C x 9/5) + 32`
- Fahrenheit to Celsius: `C = (F - 32) x 5/9`
- Celsius to Kelvin: `K = C + 273.15`
- Kelvin to Celsius: `C = K - 273.15`

For Kelvin to Fahrenheit and the other combinations, the program first changes the value to Celsius and then to the required scale.

## What I practiced in this task
- Core Java: methods, if-else and switch
- Taking user input using Scanner
- Mathematical operations and formulas
- Exception handling for wrong input

## Project Structure
```
task-2-temperature-converter/
├── src/
│   ├── TemperatureConverter.java   # all the formulas and conversion methods
│   └── Main.java                   # menu and taking input
└── README.md
```

## How to Run

### In VS Code
1. Open the `task-2-temperature-converter` folder in VS Code.
2. Open `src/Main.java` and click the Run button above `main` (or press F5).
3. Type the inputs in the terminal.

### In the terminal
```bash
cd task-2-temperature-converter
javac -d bin src/*.java
java -cp bin Main
```

## Sample Output
```
Choose the INPUT scale:
1. Celsius
2. Fahrenheit
3. Kelvin
Enter your choice: 1

Choose the OUTPUT scale:
1. Celsius
2. Fahrenheit
3. Kelvin
Enter your choice: 2

Enter the temperature in Celsius: 100

Result: 100.00 Celsius = 212.00 Fahrenheit
```
