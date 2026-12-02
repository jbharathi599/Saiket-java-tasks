# Text File Analyzer

This is a console program made in core Java. It reads a text file and shows the number of lines, words and characters. It can also search for a word in the file and tell on which lines the word is found.

## What it can do
- Reads any text file whose name or path the user enters
- Counts lines, words and characters (with and without spaces)
- Searches for a word, ignoring capital and small letters
- Shows how many times the word is found and prints those lines
- Can open a different file without closing the program
- Shows proper error messages if the file is not found or cannot be read

## What I practiced in this task
- File I/O: `BufferedReader`, `Files` and `Paths`, with try-with-resources
- String manipulation: `trim()`, `split()`, `toLowerCase()`, `replaceAll()`, `equals()`
- Exception handling: `IOException`, `NoSuchFileException`
- Collections: `ArrayList` to store the lines of the file
- Dividing the code into classes (file logic in one class, input and output in another)

## Project Structure
```
task-5-text-file-analyzer/
├── src/
│   ├── TextFileAnalyzer.java   # reading the file, counting and searching
│   └── Main.java               # menu, input and error handling
├── sample.txt                  # sample file to test the program
└── README.md
```

## How to Run

### In VS Code
1. Open the `task-5-text-file-analyzer` folder in VS Code (open this exact folder so that `sample.txt` is found).
2. Open `src/Main.java` and click the Run button above `main` (or press F5).
3. Press Enter to use `sample.txt`, or type the name or full path of another text file.

### In the terminal
```bash
cd task-5-text-file-analyzer
javac -d bin src/*.java
java -cp bin Main
```

## Sample Output
```
Enter the file name (press Enter for sample.txt):
File loaded: sample.txt

----------- MENU -----------
1. Show file statistics
2. Search for a word
3. Open a different file
0. Exit
----------------------------
Enter your choice: 1

------ FILE STATISTICS ------
File name                  : sample.txt
Number of lines            : 6
Number of words            : 52
Characters (with spaces)   : 314
Characters (without spaces): 267
-----------------------------

Enter your choice: 2
Enter the word to search: java
The word "java" was found 3 time(s):
  Line 1: Java is a popular programming language.
  Line 4: Learning Java takes practice. The more programs you write, the better you get.
  Line 5: File handling in Java is easy once you understand streams and exceptions.
```
