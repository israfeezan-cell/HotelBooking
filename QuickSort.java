import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class QuickSort {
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
        quickSort(leadTime, rows, 0, n - 1);
        long end = System.nanoTime();

        // Save the sorted data
        List<String> output = new ArrayList<>();
        output.add(header);
        output.addAll(List.of(rows));
        Files.write(Path.of("quick_sorted.csv"), output);

        System.out.println("Records sorted: " + n);
        System.out.println("Time taken: " + (end - start) / 1_000_000_000.0 + " seconds");
    }

    static void quickSort(int[] key, String[] rows, int low, int high) {
        if (low >= high) return;

        int pivot = key[(low + high) / 2];
        int i = low;
        int j = high;

        while (i <= j) {
            while (key[i] < pivot) i++;
            while (key[j] > pivot) j--;

            if (i <= j) {
                int k = key[i];
                key[i] = key[j];
                key[j] = k;

                String r = rows[i];
                rows[i] = rows[j];
                rows[j] = r;

                i++;
                j--;
            }
        }

        quickSort(key, rows, low, j);
        quickSort(key, rows, i, high);
    }
}
