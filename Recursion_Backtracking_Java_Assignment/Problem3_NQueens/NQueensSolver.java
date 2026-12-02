import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Problem 3: Optimized N-Queens using a 1D board and diagonal tracking arrays.
 *
 * board[row] = column where the queen is placed in that row.
 * col[c] checks an occupied column.
 * diag1[row - col + n - 1] checks one diagonal direction.
 * diag2[row + col] checks the other diagonal direction.
 */
public class NQueensSolver {

    private final int n;
    private final int[] board;
    private final boolean[] col;
    private final boolean[] diag1;
    private final boolean[] diag2;
    private final boolean[][] forbidden;
    private final List<int[]> allSolutions = new ArrayList<>();

    public NQueensSolver(int n, boolean[][] forbidden) {
        if (n <= 0) {
            throw new IllegalArgumentException("N must be greater than zero.");
        }

        this.n = n;
        this.board = new int[n];
        Arrays.fill(board, -1);

        this.col = new boolean[n];
        this.diag1 = new boolean[2 * n - 1];
        this.diag2 = new boolean[2 * n - 1];

        if (forbidden == null) {
            this.forbidden = new boolean[n][n];
        } else {
            if (forbidden.length != n) {
                throw new IllegalArgumentException("Forbidden matrix must be n x n.");
            }
            this.forbidden = new boolean[n][n];
            for (int r = 0; r < n; r++) {
                if (forbidden[r].length != n) {
                    throw new IllegalArgumentException("Forbidden matrix must be n x n.");
                }
                this.forbidden[r] = Arrays.copyOf(forbidden[r], n);
            }
        }
    }

    private boolean isSafe(int row, int c) {
        int d1 = row - c + n - 1;
        int d2 = row + c;

        return !forbidden[row][c]
                && !col[c]
                && !diag1[d1]
                && !diag2[d2];
    }

    private void placeQueen(int row, int c) {
        int d1 = row - c + n - 1;
        int d2 = row + c;

        board[row] = c;
        col[c] = true;
        diag1[d1] = true;
        diag2[d2] = true;
    }

    private void removeQueen(int row, int c) {
        int d1 = row - c + n - 1;
        int d2 = row + c;

        board[row] = -1;
        col[c] = false;
        diag1[d1] = false;
        diag2[d2] = false;
    }

    // Find and store all valid solutions.
    private void solveAllFromRow(int row) {
        if (row == n) {
            allSolutions.add(Arrays.copyOf(board, n));
            return;
        }

        for (int c = 0; c < n; c++) {
            if (isSafe(row, c)) {
                placeQueen(row, c);
                solveAllFromRow(row + 1);
                removeQueen(row, c);
            }
        }
    }

    public List<int[]> solveAll() {
        allSolutions.clear();
        solveAllFromRow(0);
        return new ArrayList<>(allSolutions);
    }

    // Stop as soon as the first valid solution is found.
    private boolean solveOneFromRow(int row) {
        if (row == n) {
            return true;
        }

        for (int c = 0; c < n; c++) {
            if (isSafe(row, c)) {
                placeQueen(row, c);

                if (solveOneFromRow(row + 1)) {
                    return true;
                }

                removeQueen(row, c);
            }
        }

        return false;
    }

    public int[] solveOne() {
        Arrays.fill(board, -1);
        Arrays.fill(col, false);
        Arrays.fill(diag1, false);
        Arrays.fill(diag2, false);

        if (solveOneFromRow(0)) {
            return Arrays.copyOf(board, n);
        }

        return null;
    }

    public static void printBoard(int[] solution) {
        if (solution == null) {
            System.out.println("No solution exists.");
            return;
        }

        for (int r = 0; r < solution.length; r++) {
            for (int c = 0; c < solution.length; c++) {
                System.out.print(solution[r] == c ? "Q " : ". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // N = 4: find the first solution.
        NQueensSolver fourQueens = new NQueensSolver(4, null);
        int[] first = fourQueens.solveOne();

        System.out.println("First solution for N = 4:");
        printBoard(first);
        System.out.println("1D board representation: " + Arrays.toString(first));

        // Count all solutions for N = 4 and N = 8.
        NQueensSolver countFour = new NQueensSolver(4, null);
        System.out.println("\nNumber of solutions for N = 4: "
                + countFour.solveAll().size());

        NQueensSolver countEight = new NQueensSolver(8, null);
        System.out.println("Number of solutions for N = 8: "
                + countEight.solveAll().size());

        // Example with forbidden square at row 0, column 0.
        boolean[][] blocked = new boolean[4][4];
        blocked[0][0] = true;

        NQueensSolver withForbidden = new NQueensSolver(4, blocked);
        System.out.println("\nOne solution with (0,0) forbidden:");
        printBoard(withForbidden.solveOne());
    }
}
