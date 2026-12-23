import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SelectionSort {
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
        selectionSort(leadTime, rows);
        long end = System.nanoTime();

        // Save the sorted data
        List<String> output = new ArrayList<>();
        output.add(header);
        output.addAll(List.of(rows));
        Files.write(Path.of("selection_sorted.csv"), output);

        System.out.println("Records sorted: " + n);
        System.out.println("Time taken: " + (end - start) / 1_000_000_000.0 + " seconds");
    }

    static void selectionSort(int[] key, String[] rows) {
        for (int i = 0; i < key.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < key.length; j++) {
                if (key[j] < key[min]) {
                    min = j;
                }
            }

            int k = key[i];
            key[i] = key[min];
            key[min] = k;

            String r = rows[i];
            rows[i] = rows[min];
            rows[min] = r;
        }
    }
}
