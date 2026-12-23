import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class BSTSearch {
    static class Node {
        int value;
        int row;       // first row with this value
        int count = 1; // how many rows have this value
        Node left, right;

        Node(int value, int row) {
            this.value = value;
            this.row = row;
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.print("Enter lead_time to search: ");
        int target;
        try (Scanner sc = new Scanner(System.in)) {
            target = sc.nextInt();
        }

        // Time includes reading the file and building the tree
        long start = System.nanoTime();
        List<String> lines = Files.readAllLines(Path.of("hotel_bookings.csv"));
        Node root = null;
        for (int i = 1; i < lines.size(); i++) {
            int value = Integer.parseInt(lines.get(i).split(",")[2]);
            root = insert(root, value, i);
        }
        Node found = search(root, target);
        long end = System.nanoTime();

        if (found == null) {
            System.out.println("Not found");
        } else {
            System.out.println("Found at row " + (found.row + 1));
            System.out.println("Records with this value: " + found.count);
            System.out.println(lines.get(found.row));
        }
        System.out.println("Time taken: " + (end - start) / 1_000_000_000.0 + " seconds");
    }

    static Node insert(Node root, int value, int row) {
        if (root == null) return new Node(value, row);

        if (value < root.value) root.left = insert(root.left, value, row);
        else if (value > root.value) root.right = insert(root.right, value, row);
        else root.count++;
        return root;
    }

    static Node search(Node root, int target) {
        while (root != null && root.value != target) {
            root = target < root.value ? root.left : root.right;
        }
        return root;
    }
}
