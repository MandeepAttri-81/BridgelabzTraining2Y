import java.io.IOException;
import java.nio.file.*;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

/*
 * Problem 1: Calculate the total size of a directory recursively and iteratively.
 *
 * Run:
 *   javac DirectorySize.java
 *   java DirectorySize "C:\\path\\to\\folder"
 *
 * Symbolic links are followed, but a real directory is processed only once.
 * This prevents cycles caused by symbolic links.
 */
public class DirectorySize {

    // Recursive approach
    public static long getSizeRecursive(Path item, Set<Path> visited) throws IOException {
        Path realPath = item.toRealPath();

        if (Files.isDirectory(realPath)) {
            // Stop if this directory has already been visited.
            if (!visited.add(realPath)) {
                return 0;
            }

            long total = 0;

            try (DirectoryStream<Path> children = Files.newDirectoryStream(realPath)) {
                for (Path child : children) {
                    total += getSizeRecursive(child, visited);
                }
            }

            return total;
        }

        if (Files.isRegularFile(realPath)) {
            return Files.size(realPath);
        }

        return 0;
    }

    // Iterative approach using an explicit stack
    public static long getSizeIterative(Path root) throws IOException {
        Stack<Path> stack = new Stack<>();
        Set<Path> visited = new HashSet<>();
        long total = 0;

        stack.push(root);

        while (!stack.isEmpty()) {
            Path item = stack.pop();
            Path realPath = item.toRealPath();

            if (Files.isDirectory(realPath)) {
                if (!visited.add(realPath)) {
                    continue;
                }

                try (DirectoryStream<Path> children = Files.newDirectoryStream(realPath)) {
                    for (Path child : children) {
                        stack.push(child);
                    }
                }
            } else if (Files.isRegularFile(realPath)) {
                total += Files.size(realPath);
            }
        }

        return total;
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a directory path.");
            System.out.println("Example: java DirectorySize \"C:\\Users\\YourName\\Documents\"");
            return;
        }

        Path root = Paths.get(args[0]);

        if (!Files.exists(root)) {
            System.out.println("The given path does not exist.");
            return;
        }

        try {
            long recursiveSize = getSizeRecursive(root, new HashSet<>());
            long iterativeSize = getSizeIterative(root);

            System.out.println("Recursive directory size: " + recursiveSize + " bytes");
            System.out.println("Iterative directory size: " + iterativeSize + " bytes");
        } catch (IOException e) {
            System.out.println("Could not read a file or directory: " + e.getMessage());
        }
    }
}
