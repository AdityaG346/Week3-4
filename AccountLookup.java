import java.util.*;

public class AccountLookup {

    // 🔹 Linear Search (first & last occurrence)
    public static void linearSearch(String[] arr, String target) {
        int first = -1, last = -1;
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                if (first == -1) first = i;
                last = i;
            }
        }

        if (first != -1) {
            System.out.println("Linear Search:");
            System.out.println("First occurrence at index: " + first);
            System.out.println("Last occurrence at index: " + last);
        } else {
            System.out.println("Element not found");
        }

        System.out.println("Comparisons: " + comparisons);
    }

    // 🔹 Binary Search (first occurrence)
    public static int firstOccurrence(String[] arr, String target, int[] comparisons) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            comparisons[0]++;
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                result = mid;
                high = mid - 1; // move left
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    // 🔹 Binary Search (last occurrence)
    public static int lastOccurrence(String[] arr, String target, int[] comparisons) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            comparisons[0]++;
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                result = mid;
                low = mid + 1; // move right
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    // 🔹 Binary Search wrapper
    public static void binarySearch(String[] arr, String target) {
        int[] comparisons = {0};

        int first = firstOccurrence(arr, target, comparisons);
        int last = lastOccurrence(arr, target, comparisons);

        if (first != -1) {
            int count = last - first + 1;

            System.out.println("\nBinary Search:");
            System.out.println("First occurrence: " + first);
            System.out.println("Last occurrence: " + last);
            System.out.println("Count: " + count);
        } else {
            System.out.println("\nElement not found");
        }

        System.out.println("Comparisons: " + comparisons[0]);
    }

    public static void main(String[] args) {

        // 🔹 Sorted logs (required for Binary Search)
        String[] logs = {"accA", "accB", "accB", "accC"};

        String target = "accB";

        System.out.println("Logs: " + Arrays.toString(logs));

        // 🔹 Linear Search
        linearSearch(logs, target);

        // 🔹 Binary Search
        binarySearch(logs, target);
    }
}