import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class InsertionSort {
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
        insertionSort(leadTime, rows);
        long end = System.nanoTime();

        // Save the sorted data
        List<String> output = new ArrayList<>();
        output.add(header);
        output.addAll(List.of(rows));
        Files.write(Path.of("insertion_sorted.csv"), output);

        System.out.println("Records sorted: " + n);
        System.out.println("Time taken: " + (end - start) / 1_000_000_000.0 + " seconds");
    }

    static void insertionSort(int[] key, String[] rows) {
        for (int i = 1; i < key.length; i++) {
            int k = key[i];
            String r = rows[i];
            int j = i - 1;

            while (j >= 0 && key[j] > k) {
                key[j + 1] = key[j];
                rows[j + 1] = rows[j];
                j--;
            }

            key[j + 1] = k;
            rows[j + 1] = r;
        }
    }
}
