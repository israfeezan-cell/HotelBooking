import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) throws IOException {
        System.out.print("Enter lead_time to search: ");
        int target;
        try (Scanner sc = new Scanner(System.in)) {
            target = sc.nextInt();
        }

        // Time includes reading the sorted file
        long start = System.nanoTime();
        List<String> lines = Files.readAllLines(Path.of("quick_sorted.csv"));
        int index = binarySearch(lines, target);
        long end = System.nanoTime();

        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Found at row " + (index + 1));
            System.out.println(lines.get(index));
        }
        System.out.println("Time taken: " + (end - start) / 1_000_000_000.0 + " seconds");
    }

    static int binarySearch(List<String> lines, int target) {
        int low = 1; // line 0 is the heading
        int high = lines.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int value = Integer.parseInt(lines.get(mid).split(",")[2]);

            if (value == target) return mid;
            if (value < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}
