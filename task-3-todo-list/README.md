# To-Do List Application

This is a console to-do list made in core Java. The user can add tasks, see the list, mark tasks as complete and delete tasks. Each task is an object of a `Task` class.

## What it can do
- Add a new task
- View all tasks with their status (Pending or Completed)
- Mark a task as complete
- Delete a task
- Shows how many tasks are completed out of the total
- Checks the input, so empty titles, wrong task numbers and letters instead of numbers are handled

## What I practiced in this task
- Object-oriented programming: classes, objects, constructor, private variables with getters
- Data structure: `ArrayList` to store the tasks
- Conditional statements: if-else and switch
- Taking user input using Scanner

## How the classes are divided
- `Task` - stores the title and the status of one task
- `TaskManager` - keeps the `ArrayList` of tasks and has the methods to add, complete and delete
- `Main` - shows the menu and takes input from the user

## Project Structure
```
task-3-todo-list/
├── src/
│   ├── Task.java
│   ├── TaskManager.java
│   └── Main.java
└── README.md
```

## How to Run

### In VS Code
1. Open the `task-3-todo-list` folder in VS Code.
2. Open `src/Main.java` and click the Run button above `main` (or press F5).
3. Type the inputs in the terminal.

### In the terminal
```bash
cd task-3-todo-list
javac -d bin src/*.java
java -cp bin Main
```

## Sample Output
```
----------- MENU -----------
1. Add a task
2. View all tasks
3. Mark a task as complete
4. Delete a task
0. Exit
----------------------------
Enter your choice: 2

--------- YOUR TASKS ---------
1. [X] Finish Java assignment (Completed)
2. [ ] Push code to GitHub (Pending)
------------------------------
1 of 2 tasks completed.
```
