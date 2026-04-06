import java.util.*;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return name + "(" + riskScore + ")";
    }
}

public class ClientRiskRanking {

    // 🔹 Bubble Sort (Ascending by riskScore)
    public static void bubbleSort(List<Client> list) {
        int n = list.size();
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).riskScore > list.get(j + 1).riskScore) {
                    Collections.swap(list, j, j + 1);
                    swaps++;
                    swapped = true;

                    // visualize swaps
                    System.out.println("Swap: " + list);
                }
            }

            if (!swapped) break;
        }

        System.out.println("Bubble (Ascending): " + list);
        System.out.println("Total Swaps: " + swaps);
    }

    // 🔹 Insertion Sort (Descending by riskScore + accountBalance)
    public static void insertionSort(List<Client> list) {
        int n = list.size();

        for (int i = 1; i < n; i++) {
            Client key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                  (list.get(j).riskScore < key.riskScore ||
                  (list.get(j).riskScore == key.riskScore &&
                   list.get(j).accountBalance < key.accountBalance))) {

                list.set(j + 1, list.get(j));
                j--;
            }

            list.set(j + 1, key);
        }

        System.out.println("Insertion (Descending): " + list);
    }

    // 🔹 Top 10 highest risk clients
    public static void topClients(List<Client> list, int k) {
        System.out.print("Top " + k + " risks: ");
        for (int i = 0; i < Math.min(k, list.size()); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        List<Client> clients = new ArrayList<>();

        // Sample Input
        clients.add(new Client("A", 20, 5000));
        clients.add(new Client("B", 50, 2000));
        clients.add(new Client("C", 80, 3000));

        // Make copies for different sorts
        List<Client> bubbleList = new ArrayList<>(clients);
        List<Client> insertionList = new ArrayList<>(clients);

        // 🔹 Bubble Sort (Ascending)
        bubbleSort(bubbleList);

        // 🔹 Insertion Sort (Descending)
        insertionSort(insertionList);

        // 🔹 Top 10 highest risk clients
        topClients(insertionList, 10);
    }
}