RECURSION AND BACKTRACKING - JAVA ASSIGNMENT

This ZIP contains complete Java source code for the three practical problems
in the supplied assignment PDF.

FOLDER 1: Problem1_DirectorySize
File: DirectorySize.java
- Recursive directory-size calculation
- Iterative directory-size calculation using Stack
- Symbolic-link cycle protection using canonical paths
- Run with a real folder path as a command-line argument

Compile:
    javac DirectorySize.java

Run:
    java DirectorySize "C:\Users\YourName\Documents"

FOLDER 2: Problem2_WordSearch
File: WordSearch.java
- Searches the given 4x4 grid for DREAM
- Allows horizontal, vertical and diagonal movement
- Does not allow reusing a cell in one path
- Includes both first-match search and all-path search

Compile and run:
    javac WordSearch.java
    java WordSearch

Expected result:
    The word DREAM exists.
    One path is (2,0) -> (1,1) -> (1,2) -> (2,2) -> (2,3).

FOLDER 3: Problem3_NQueens
File: NQueensSolver.java
- Optimized 1D board representation
- Column and diagonal tracking arrays
- Finds the first solution
- Finds all solutions
- Supports forbidden squares

Compile and run:
    javac NQueensSolver.java
    java NQueensSolver

Expected standard counts:
    N = 4: 2 solutions
    N = 8: 92 solutions

NOTES
- Use Java 8 or later.
- Each folder contains an independent Java program.
- Open a terminal in the relevant folder before compiling.
- The assignment's written explanations and dry runs are separate from these
  runnable Java source files.
