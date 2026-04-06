import java.util.*;

class Asset {
    String name;
    double returnRate;
    double volatility;

    Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return name + ":" + returnRate + "%";
    }
}

public class PortfolioSorting {

    // 🔹 Merge Sort (Stable, Ascending by returnRate)
    public static void mergeSort(List<Asset> list, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;
        mergeSort(list, left, mid);
        mergeSort(list, mid + 1, right);
        merge(list, left, mid, right);
    }

    private static void merge(List<Asset> list, int left, int mid, int right) {
        List<Asset> temp = new ArrayList<>();

        int i = left, j = mid + 1;

        while (i <= mid && j <= right) {
            if (list.get(i).returnRate <= list.get(j).returnRate) {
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

    // 🔹 Insertion Sort (used in hybrid quick sort)
    private static void insertionSort(List<Asset> list, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            Asset key = list.get(i);
            int j = i - 1;

            while (j >= low &&
                  (list.get(j).returnRate < key.returnRate ||
                  (list.get(j).returnRate == key.returnRate &&
                   list.get(j).volatility > key.volatility))) {

                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // 🔹 Median of 3 pivot selection
    private static int medianOfThree(List<Asset> list, int low, int high) {
        int mid = (low + high) / 2;

        Asset a = list.get(low);
        Asset b = list.get(mid);
        Asset c = list.get(high);

        if ((a.returnRate > b.returnRate && a.returnRate < c.returnRate) ||
            (a.returnRate < b.returnRate && a.returnRate > c.returnRate)) return low;

        if ((b.returnRate > a.returnRate && b.returnRate < c.returnRate) ||
            (b.returnRate < a.returnRate && b.returnRate > c.returnRate)) return mid;

        return high;
    }

    // 🔹 Quick Sort (Hybrid)
    public static void quickSort(List<Asset> list, int low, int high) {
        if (high - low < 10) { // small partition optimization
            insertionSort(list, low, high);
            return;
        }

        if (low < high) {
            int pivotIndex = medianOfThree(list, low, high);
            Collections.swap(list, pivotIndex, high);

            int pi = partition(list, low, high);

            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    // 🔹 Partition (DESC returnRate, ASC volatility)
    private static int partition(List<Asset> list, int low, int high) {
        Asset pivot = list.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).returnRate > pivot.returnRate ||
               (list.get(j).returnRate == pivot.returnRate &&
                list.get(j).volatility < pivot.volatility)) {

                i++;
                Collections.swap(list, i, j);
            }
        }

        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    public static void main(String[] args) {

        List<Asset> assets = new ArrayList<>();
        assets.add(new Asset("AAPL", 12, 5));
        assets.add(new Asset("TSLA", 8, 7));
        assets.add(new Asset("GOOG", 15, 4));

        // 🔹 Merge Sort (Ascending)
        List<Asset> mergeList = new ArrayList<>(assets);
        mergeSort(mergeList, 0, mergeList.size() - 1);
        System.out.println("MergeSort (asc): " + mergeList);

        // 🔹 Quick Sort (Descending + volatility asc)
        List<Asset> quickList = new ArrayList<>(assets);
        quickSort(quickList, 0, quickList.size() - 1);
        System.out.println("QuickSort (desc): " + quickList);
    }
}