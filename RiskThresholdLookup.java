import java.util.*;

public class RiskThresholdLookup {

    // 🔹 Linear Search (unsorted)
    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear: Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Linear: Threshold not found");
        }

        System.out.println("Comparisons: " + comparisons);
    }

    // 🔹 Binary Search for insertion position (lower_bound)
    public static int lowerBound(int[] arr, int target, int[] comparisons) {
        int low = 0, high = arr.length;

        while (low < high) {
            comparisons[0]++;
            int mid = (low + high) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // 🔹 Floor & Ceiling
    public static void findFloorCeil(int[] arr, int target) {
        int[] comparisons = {0};

        int pos = lowerBound(arr, target, comparisons);

        Integer floor = (pos > 0) ? arr[pos - 1] : null;
        Integer ceil = (pos < arr.length) ? arr[pos] : null;

        System.out.println("\nBinary Search:");
        System.out.println("Insertion Position: " + pos);
        System.out.println("Floor (<= target): " + (floor != null ? floor : "none"));
        System.out.println("Ceiling (>= target): " + (ceil != null ? ceil : "none"));
        System.out.println("Comparisons: " + comparisons[0]);
    }

    public static void main(String[] args) {

        // 🔹 Unsorted for Linear Search
        int[] unsorted = {50, 10, 100, 25};

        // 🔹 Sorted for Binary Search
        int[] sorted = {10, 25, 50, 100};

        int target = 30;

        System.out.println("Unsorted Risks: " + Arrays.toString(unsorted));
        linearSearch(unsorted, target);

        System.out.println("\nSorted Risks: " + Arrays.toString(sorted));
        findFloorCeil(sorted, target);
    }
}