import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MergeSort {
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
        mergeSort(leadTime, rows, 0, n - 1);
        long end = System.nanoTime();

        // Save the sorted data
        List<String> output = new ArrayList<>();
        output.add(header);
        output.addAll(List.of(rows));
        Files.write(Path.of("merge_sorted.csv"), output);

        System.out.println("Records sorted: " + n);
        System.out.println("Time taken: " + (end - start) / 1_000_000_000.0 + " seconds");
    }

    static void mergeSort(int[] key, String[] rows, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;
        mergeSort(key, rows, left, mid);
        mergeSort(key, rows, mid + 1, right);
        merge(key, rows, left, mid, right);
    }

    static void merge(int[] key, String[] rows, int left, int mid, int right) {
        int size = right - left + 1;
        int[] tempKey = new int[size];
        String[] tempRows = new String[size];
        int i = left;
        int j = mid + 1;

        for (int t = 0; t < size; t++) {
            if (j > right || (i <= mid && key[i] <= key[j])) {
                tempKey[t] = key[i];
                tempRows[t] = rows[i++];
            } else {
                tempKey[t] = key[j];
                tempRows[t] = rows[j++];
            }
        }

        System.arraycopy(tempKey, 0, key, left, size);
        System.arraycopy(tempRows, 0, rows, left, size);
    }
}
