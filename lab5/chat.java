import java.util.Scanner;

public class KnapsackDP {
    private int num;
    private int targetWeight;
    private int[] value;
    private int[] weight;
    private Integer[][] totalValue;
    private String[][] solution;

    KnapsackDP(String input) {
        Scanner str = new Scanner(input);
        num = str.nextInt(); // Read the number of items
        targetWeight = str.nextInt(); // Read the target weight

        // Initialize arrays with +1 for 1-indexing to make it easier to work with the algorithms
        value = new int[num + 1];
        weight = new int[num + 1];
        totalValue = new Integer[num + 1][targetWeight + 1];
        solution = new String[num + 1][targetWeight + 1];

        for (int i = 1; i <= num && str.hasNext(); i++) {
            value[i] = str.nextInt(); // Read the value of the ith item
            weight[i] = str.nextInt(); // Read the weight of the ith item
        }

        str.close();
    }

    private int recMemo(int n, int w) {
        // Base case: no items or no capacity
        if (n == 0 || w == 0) {
            solution[n][w] = ""; // No items to include
            return 0;
        }

        // If value already computed, return it
        if (totalValue[n][w] != null) {
            return totalValue[n][w];
        }

        // If weight of nth item is more than capacity, skip it
        if (weight[n] > w) {
            totalValue[n][w] = recMemo(n - 1, w);
            solution[n][w] = solution[n-1][w];
        } else {
            // Compute the value excluding and including the nth item
            int exclude = recMemo(n - 1, w);
            int include = value[n] + recMemo(n - 1, w - weight[n]);

            // Choose the maximum of including or excluding the item
            if (include > exclude) {
                totalValue[n][w] = include;
                solution[n][w] = appendItem(solution[n-1][w - weight[n]], n);
            } else {
                totalValue[n][w] = exclude;
                solution[n][w] = solution[n-1][w];
            }
        }
        
        return totalValue[n][w];
    }

    private String appendItem(String sol, int itemIndex) {
        if (sol == null || sol.isEmpty()) {
            return String.valueOf(itemIndex);
        } else {
            return sol + ", " + itemIndex;
        }
    }

    public static String recMemo(String s) {
        KnapsackDP ks = new KnapsackDP(s);
        
        int maxValue = ks.recMemo(ks.num, ks.targetWeight);
        String itemSolution = ks.solution[ks.num][ks.targetWeight] != null ? ks.solution[ks.num][ks.targetWeight] : "";
        return "Items included: " + itemSolution + ", Total value = " + maxValue;
    }
}