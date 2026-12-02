import java.util.ArrayList;
import java.util.List;

/*
 * Problem 2: Find a word in a grid.
 * Movement is allowed horizontally, vertically, and diagonally.
 * A cell can be used only once in one path.
 */
public class WordSearch {

    private static final int[] ROW_DIR = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] COL_DIR = {-1, 0, 1, -1, 1, -1, 0, 1};

    static class Cell {
        int row;
        int col;

        Cell(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public String toString() {
            return "(" + row + "," + col + ")";
        }
    }

    // Returns true if at least one path exists.
    public static boolean exists(char[][] grid, String word) {
        if (word == null || word.length() == 0 || grid.length == 0) {
            return false;
        }

        boolean[][] visited = new boolean[grid.length][grid[0].length];

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == word.charAt(0)
                        && search(grid, word, r, c, 0, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean search(char[][] grid, String word, int row, int col,
                                   int index, boolean[][] visited) {
        if (row < 0 || row >= grid.length
                || col < 0 || col >= grid[0].length) {
            return false;
        }

        if (visited[row][col] || grid[row][col] != word.charAt(index)) {
            return false;
        }

        if (index == word.length() - 1) {
            return true;
        }

        visited[row][col] = true;

        for (int d = 0; d < 8; d++) {
            int nextRow = row + ROW_DIR[d];
            int nextCol = col + COL_DIR[d];

            if (search(grid, word, nextRow, nextCol, index + 1, visited)) {
                visited[row][col] = false;
                return true;
            }
        }

        // Undo the current choice before trying another path.
        visited[row][col] = false;
        return false;
    }

    // Returns every distinct coordinate path that forms the word.
    public static List<List<Cell>> findAllPaths(char[][] grid, String word) {
        List<List<Cell>> results = new ArrayList<>();

        if (word == null || word.length() == 0 || grid.length == 0) {
            return results;
        }

        boolean[][] visited = new boolean[grid.length][grid[0].length];
        List<Cell> currentPath = new ArrayList<>();

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == word.charAt(0)) {
                    findAll(grid, word, r, c, 0, visited, currentPath, results);
                }
            }
        }

        return results;
    }

    private static void findAll(char[][] grid, String word, int row, int col,
                                int index, boolean[][] visited,
                                List<Cell> currentPath,
                                List<List<Cell>> results) {
        if (row < 0 || row >= grid.length
                || col < 0 || col >= grid[0].length
                || visited[row][col]
                || grid[row][col] != word.charAt(index)) {
            return;
        }

        visited[row][col] = true;
        currentPath.add(new Cell(row, col));

        if (index == word.length() - 1) {
            results.add(new ArrayList<>(currentPath));
        } else {
            for (int d = 0; d < 8; d++) {
                findAll(grid, word,
                        row + ROW_DIR[d], col + COL_DIR[d],
                        index + 1, visited, currentPath, results);
            }
        }

        // Backtrack: restore both visited state and current path.
        currentPath.remove(currentPath.size() - 1);
        visited[row][col] = false;
    }

    public static void main(String[] args) {
        char[][] grid = {
                {'C', 'A', 'T', 'S'},
                {'O', 'R', 'E', 'A'},
                {'D', 'E', 'A', 'M'},
                {'E', 'L', 'L', 'S'}
        };

        String word = "DREAM";

        System.out.println("Grid:");
        for (char[] row : grid) {
            for (char ch : row) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }

        System.out.println("\nDoes the word " + word + " exist? " + exists(grid, word));

        List<List<Cell>> paths = findAllPaths(grid, word);
        System.out.println("Number of paths found: " + paths.size());

        for (List<Cell> path : paths) {
            System.out.println(path);
        }
    }
}
