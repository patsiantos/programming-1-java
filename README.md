# Programming I in Java (ID1018, KTH)

These are my solutions to the assignments in ID1018 Programming I at KTH. I took the course in autumn 2025. Everything is plain Java with no libraries.

## A note on who wrote what

The assignments started from templates by the teacher, Fadil Galjic. I kept his headers and added my solutions in the missing sections (mostly where it says `// add code here`).

## What is in here

| Folder | What the program does |
| --- | --- |
| `assignment-1-temperatures` | Reads temperatures for a number of weeks and prints the lowest, highest and average value for each week and for the whole period. `Temperatures1` does it all in `main`. `Temperatures2` splits the work into `min`, `max` and `sum` methods. |
| `assignment-2-synonyms` | Reads lines like `word \| synonym, synonym` from a text file, then adds and removes lines and synonyms, sorts everything with selection sort and writes the result to `SynonymData2.txt`. `HandleStrings` is a small string demo from the course. |
| `assignment-3-number-sequences` | A `NumberSequence` interface with two versions, one that stores the numbers in an array and one that uses linked nodes. Both can add, insert, remove and search numbers. `NumberSequenceTest` tries the methods out. |
| `exercises/exercise-1` | Small first programs: book cost from number of books and price, multiplying two numbers, and two programs that read some data and save it to a text file. |
| `exercises/exercise-2` | Reads 10 integers and prints the smallest and the mean. Reads a 3 x 4 matrix and prints the largest value and the mean of each row. |

## How to run

You need a JDK (I used Java 21). Go into a folder, compile, and run the class you want:

```
cd assignment-3-number-sequences
javac *.java
java NumberSequenceTest
```

`NumberSequenceTest` uses the array version. To test the linked version, swap the commented line near the top of `main`.

The temperature programs read from the keyboard. First you type the number of weeks, then the number of measurements per week, then the temperatures:

```
cd assignment-1-temperatures
javac *.java
java Temperatures1
```

`SynonymUser` has to be run from inside `assignment-2-synonyms` so it can find `SynonymData1.txt`. Running it overwrites `SynonymData2.txt`.
