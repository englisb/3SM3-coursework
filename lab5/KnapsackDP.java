package lab5;

import java.util.Scanner;

/**
 * KnapsackDP
 */
public class KnapsackDP {
    private int num;
    private int targetWeight;
    private int[] value;
    private int[] weight;
    private int[][] x;
    private int[][] totalValue;
    private int[][] totalWeight;

    
    KnapsackDP(String input){
        Scanner str = new Scanner(input);
        num = str.nextInt(); // Read the number of items
        targetWeight = str.nextInt(); // Read the target weight

        // Initialize arrays with +1 for 1-indexing to make it easier to work with the algorithms
        value = new int[num + 1];
        weight = new int[num + 1];
        totalValue = new int[num + 1][targetWeight + 1];
        totalWeight = new int[num + 1][targetWeight + 1];

        for (int i = 1; i <= num && str.hasNext(); i++) {
            value[i] = str.nextInt();
            weight[i] = str.nextInt();
        }

        str.close();
    }


    public static String recMemo(String s){
        KnapsackDP ks = new KnapsackDP(s);
        

    

        int[] included = new int[n+1]; // 1 or 0 for included or not
        int outputValue = totalValue[n][targetWeight];
        int outputWeight = 0;
        int capacity = targetWeight;

        for (int i = num; i > 0; i--) {
            // Item is included if totalValue[i][w] is not equal to totalValue[i-1][w]
            if (totalValue[i][capacity] != totalValue[i-1][capacity]) {
                included[i] = 1; // Mark the item as included
                outputWeight += totalWeight[i]; // Add the item's weight to the output weight
                capacity -= totalWeight[i]; // Decrease the remaining capacity
            }
        }

        // Build the output string
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(included[i]).append(", ");
        }
        sb.append("total value = ").append(totalValue)
            .append(", total weight = ").append(totalWeight);

        return sb.toString();
    }

    public static String nonRec(String s){
        KnapsackDP ks = new KnapsackDP(s);

        // Populate the DP table
        for (int i = 0; i <= ks.num; i++) {
            for (int w = 0; w <= ks.targetWeight; w++) {
                if (i == 0 || w == 0) {
                    // Base case: no items or weight limit is 0, so value and weight are 0
                    ks.totalValue[i][w] = 0;
                    ks.totalWeight[i][w] = 0;
                } else if (ks.weight[i] <= w) {
                    // If the current item can fit in the knapsack
                    // Calculate value if including the current item
                    int valueIncludingCurrent = ks.value[i] + ks.totalValue[i - 1][w - ks.weight[i]];
                    // Value not including the current item
                    int valueExcludingCurrent = ks.totalValue[i - 1][w];
                    // Choose the better option
                    if (valueIncludingCurrent > valueExcludingCurrent) {
                        ks.totalValue[i][w] = valueIncludingCurrent;
                        ks.totalWeight[i][w] = ks.weight[i] + ks.totalWeight[i - 1][w - ks.weight[i]];
                    } else {
                        ks.totalValue[i][w] = valueExcludingCurrent;
                        ks.totalWeight[i][w] = ks.totalWeight[i - 1][w];
                    }
                } else {
                    // Current item cannot fit, so we carry forward the value and weight without it
                    ks.totalValue[i][w] = ks.totalValue[i - 1][w];
                    ks.totalWeight[i][w] = ks.totalWeight[i - 1][w];
                }
            }
        }


        int[] included = new int[n+1]; // 1 or 0 for included or not
        int outputValue = totalValue[n][targetWeight];
        int outputWeight = 0;
        int capacity = targetWeight;

        for (int i = num; i > 0; i--) {
            // Item is included if totalValue[i][w] is not equal to totalValue[i-1][w]
            if (totalValue[i][capacity] != totalValue[i-1][capacity]) {
                included[i] = 1; // Mark the item as included
                outputWeight += totalWeight[i]; // Add the item's weight to the output weight
                capacity -= totalWeight[i]; // Decrease the remaining capacity
            }
        }

        // Build the output string
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(included[i]).append(", ");
        }
        sb.append("total value = ").append(totalValue)
            .append(", total weight = ").append(totalWeight);

        return sb.toString();

        /*
        // Backtrack to find which items were included in the optimal solution
        StringBuilder res = new StringBuilder();
        for (int i = ks.num, w = ks.targetWeight; i > 0 && w >= 0; i--) {
            // If the value at (i, w) is different from the value at (i-1, w),
            // it means item i was included in the optimal solution.
            if (i == 0 || ks.totalValue[i][w] != ks.totalValue[i-1][w]) {
                res.insert(0, "1, ");
                w -= ks.weight[i]; // Reduce the weight by the weight of the included item
            } else {
                res.insert(0, "0, ");
            }
        }
        // Format the result string
        String resultString = res.toString();
        if (!resultString.isEmpty()) {
            resultString = resultString.substring(0, resultString.length() - 2); // Remove trailing ", "
        }
        resultString += ", total value = " + ks.totalValue[ks.num][ks.targetWeight] + 
                        ", total weight = " + ks.totalWeight[ks.num][ks.targetWeight];
        return resultString;
        */
    }
}