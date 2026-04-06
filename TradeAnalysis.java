import java.util.*;

class Trade {
    String id;
    int volume;

    Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id + ":" + volume;
    }
}

public class TradeAnalysis {

    // 🔹 Merge Sort (Ascending, Stable)
    public static void mergeSort(List<Trade> list, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;
        mergeSort(list, left, mid);
        mergeSort(list, mid + 1, right);
        merge(list, left, mid, right);
    }

    private static void merge(List<Trade> list, int left, int mid, int right) {
        List<Trade> temp = new ArrayList<>();

        int i = left, j = mid + 1;

        while (i <= mid && j <= right) {
            if (list.get(i).volume <= list.get(j).volume) {
                temp.add(list.get(i)); // stable
                i++;
            } else {
                temp.add(list.get(j));
                j++;
            }
        }

        while (i <= mid) temp.add(list.get(i++));
        while (j <= right) temp.add(list.get(j++));

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }

    // 🔹 Quick Sort (Descending)
    public static void quickSort(List<Trade> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static int partition(List<Trade> list, int low, int high) {
        int pivot = list.get(high).volume; // Lomuto pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).volume > pivot) { // DESC
                i++;
                Collections.swap(list, i, j);
            }
        }

        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    // 🔹 Merge Two Sorted Lists
    public static List<Trade> mergeTwoLists(List<Trade> a, List<Trade> b) {
        List<Trade> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < a.size() && j < b.size()) {
            if (a.get(i).volume <= b.get(j).volume) {
                result.add(a.get(i++));
            } else {
                result.add(b.get(j++));
            }
        }

        while (i < a.size()) result.add(a.get(i++));
        while (j < b.size()) result.add(b.get(j++));

        return result;
    }

    // 🔹 Total Volume
    public static int totalVolume(List<Trade> list) {
        int sum = 0;
        for (Trade t : list) {
            sum += t.volume;
        }
        return sum;
    }

    public static void main(String[] args) {

        List<Trade> trades = new ArrayList<>();
        trades.add(new Trade("trade3", 500));
        trades.add(new Trade("trade1", 100));
        trades.add(new Trade("trade2", 300));

        // 🔹 Merge Sort (Ascending)
        List<Trade> mergeList = new ArrayList<>(trades);
        mergeSort(mergeList, 0, mergeList.size() - 1);
        System.out.println("MergeSort (asc): " + mergeList);

        // 🔹 Quick Sort (Descending)
        List<Trade> quickList = new ArrayList<>(trades);
        quickSort(quickList, 0, quickList.size() - 1);
        System.out.println("QuickSort (desc): " + quickList);

        // 🔹 Merge two sorted lists (example)
        List<Trade> morning = Arrays.asList(
                new Trade("m1", 100),
                new Trade("m2", 300)
        );

        List<Trade> afternoon = Arrays.asList(
                new Trade("a1", 200),
                new Trade("a2", 400)
        );

        List<Trade> merged = mergeTwoLists(morning, afternoon);
        System.out.println("Merged List: " + merged);

        // 🔹 Total Volume
        System.out.println("Total Volume: " + totalVolume(merged));
    }
}