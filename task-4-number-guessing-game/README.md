# Number Guessing Game

This is a console game made in core Java. The program picks a random number between 1 and 100 and the user has to guess it in 7 attempts. After every guess, the program says if the guess is too high or too low.

## What it can do
- Picks a random number between 1 and 100 every time a new game starts
- Gives a hint after each wrong guess (too high or too low)
- Counts the attempts and shows how many are left
- Ends the game when the number is guessed or the 7 attempts are over
- Checks the input, so letters and numbers outside 1 to 100 are not counted as an attempt
- Keeps track of games played, games won and the best score
- User can play again and again until they type `n`

## What I practiced in this task
- Random numbers using the `Random` class
- Loops: `while` loops for the attempts and for playing again
- Conditional statements: if-else if-else
- Taking user input using Scanner and handling wrong input
- Dividing the code into classes (game logic in one class, input and output in another)

## Project Structure
```
task-4-number-guessing-game/
├── src/
│   ├── NumberGuessingGame.java   # random number, checking guesses, counting attempts
│   └── Main.java                 # taking input and showing the messages
└── README.md
```

## How to Run

### In VS Code
1. Open the `task-4-number-guessing-game` folder in VS Code.
2. Open `src/Main.java` and click the Run button above `main` (or press F5).
3. Type the inputs in the terminal.

### In the terminal
```bash
cd task-4-number-guessing-game
javac -d bin src/*.java
java -cp bin Main
```

## Sample Output
```
I have picked a number between 1 and 100.
You have 7 attempts to guess it.

Enter your guess: 50
Too high! Try a lower number. Attempts left: 6

Enter your guess: 25
Too low! Try a higher number. Attempts left: 5

Enter your guess: 37

Congratulations! You guessed it in 3 attempt(s).
New best score!
Games played: 1 | Games won: 1 | Best score: 3 attempt(s)
```
