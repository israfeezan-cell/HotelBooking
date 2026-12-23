import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class HeapSort {
    public static void main(String[] args) throws IOException {
        // Read the file
        List<String> lines = Files.readAllLines(Path.of("hotel_bookings.csv"));
        String header = lines.get(0);
        int n = lines.size() - 1;

        String[] rows = new String[n];
        int[] leadTime = new int[n];
        for (int i = 0; i < n; i++) {
            rows[i] = lines.get(i + 1);
            leadTime[i] = Integer.parseInt(rows[i].split(",")[2]); // column C
        }

        // Sort and measure the time
        System.out.println("Sorting... please wait");
        long start = System.nanoTime();
        heapSort(leadTime, rows);
        long end = System.nanoTime();

        // Save the sorted data
        List<String> output = new ArrayList<>();
        output.add(header);
        output.addAll(List.of(rows));
        Files.write(Path.of("heap_sorted.csv"), output);

        System.out.println("Records sorted: " + n);
        System.out.println("Time taken: " + (end - start) / 1_000_000_000.0 + " seconds");
    }

    static void heapSort(int[] key, String[] rows) {
        int n = key.length;

        // Build a max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(key, rows, n, i);
        }

        // Move the largest value to the end, one by one
        for (int end = n - 1; end > 0; end--) {
            swap(key, rows, 0, end);
            heapify(key, rows, end, 0);
        }
    }

    static void heapify(int[] key, String[] rows, int size, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < size && key[left] > key[largest]) largest = left;
        if (right < size && key[right] > key[largest]) largest = right;

        if (largest != root) {
            swap(key, rows, root, largest);
            heapify(key, rows, size, largest);
        }
    }

    static void swap(int[] key, String[] rows, int a, int b) {
        int k = key[a];
        key[a] = key[b];
        key[b] = k;

        String r = rows[a];
        rows[a] = rows[b];
        rows[b] = r;
    }
}
