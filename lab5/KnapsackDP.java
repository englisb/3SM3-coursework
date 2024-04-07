package lab5;

import java.util.Scanner;

/**
 * KnapsackDP implements two methods to solve the 0/1 Knapsack problem using Dynamic Programming (DP).
 * It supports a recursive memoization approach and a bottom-up DP approach.
 */
public class KnapsackDP {
    private int num; // Number of items
    private int targetWeight; // Maximum weight the knapsack can carry
    private int[] value; // Value of each item
    private int[] weight; // Weight of each item
    private int[][] x; // Auxiliary array to reconstruct the solution
    private int[][] totalValue; // DP array storing maximum value achievable with items 1..i and weight limit j
    private int[][] totalWeight; // Auxiliary DP array to store total weight corresponding to totalValue (used for solution reconstruction)

    /**
     * Constructor initializes the DP arrays and reads item values and weights from the input string.
     * @param input A string containing the number of items, the target weight, and pairs of item values and weights.
     */
    KnapsackDP(String input){
        Scanner str = new Scanner(input);
        num = str.nextInt(); // Read the number of items
        targetWeight = str.nextInt(); // Read the target weight

        // Initialize arrays. Arrays are 1-indexed to simplify logic, requiring an extra row/column.
        value = new int[num + 1];
        weight = new int[num + 1];
        totalValue = new int[num + 1][targetWeight + 1];
        totalWeight = new int[num + 1][targetWeight + 1];
        x = new int[num + 1][targetWeight + 1];

        for (int i = 1; i <= num && str.hasNext(); i++) {
            value[i] = str.nextInt(); // Read the value of the ith item
            weight[i] = str.nextInt(); // Read the weight of the ith item
        }

        // Initialize totalValue to -1 to indicate uncomputed states for memoization
        for (int i = 0; i < totalValue.length; i++) {
            for (int j = 0; j < totalValue[i].length; j++) {
                totalValue[i][j] = -1;
            }
        }

        str.close();
    }

    /**
     * Recursively computes the solution to the knapsack problem using memoization, then reconstructs the chosen items.
     * @param s The input string containing problem parameters.
     * @return A string representation of the selected items, total value, and total weight.
     */
    public static String recMemo(String s) {
        // Time Complexity: O(nW), Space Complexity: O(nW) for totalValue, totalWeight, and recursion depth
        KnapsackDP ks = new KnapsackDP(s);
        ks.memoize(ks.num, ks.targetWeight); // Compute the solution using memoization

        // Reconstruct the solution from the x array
        StringBuilder itemsIncluded = new StringBuilder();
        int t = ks.targetWeight;
        for (int i = ks.num; i > 0; i--) {
            itemsIncluded.insert(0, String.valueOf(ks.x[i][t]) + ", ");
            if (ks.x[i][t] == 1) {
                t -= ks.weight[i]; // Subtract the weight of the included item
            }
        }

        // Return the formatted solution string
        return itemsIncluded + "total value = " + ks.totalValue[ks.num][ks.targetWeight] + ", total weight = " + ks.totalWeight[ks.num][ks.targetWeight];
    }

    /**
     * Helper method for recMemo. Computes the maximum value for subproblems using memoization.
     * @param i The current item index.
     * @param t The remaining weight capacity.
     * @return The maximum value achievable with the first i items and weight limit t.
     */
    private int memoize(int i, int t) {
        // Base case: If no items left or no remaining weight, return 0.
        if (i == 0 || t == 0) {
            x[i][t] = 0;
            return 0;
        }
        // If the subproblem has already been solved, return the stored result.
        if (totalValue[i][t] != -1) {
            return totalValue[i][t];
        }
        // If the current item's weight is more than the remaining capacity, skip it.
        if (weight[i] > t) {
            x[i][t] = 0; // Not including item i
            totalValue[i][t] = memoize(i - 1, t); // Solve for the previous item with the same remaining weight
        } else {
            // Else, consider including the current item
            int valueExcluding = memoize(i - 1, t); // Value not including the current item
            int valueIncluding = value[i] + memoize(i - 1, t - weight[i]); // Value including the current item

            // Choose the better option
            if (valueIncluding > valueExcluding) {
                x[i][t] = 1; // Include the current item
                totalValue[i][t] = valueIncluding;
                totalWeight[i][t] = weight[i] + totalWeight[i-1][t - weight[i]];
            } else {
                x[i][t] = 0; // Exclude the current item
                totalValue[i][t] = valueExcluding;
                totalWeight[i][t] = totalWeight[i-1][t];
            }
        }
        return totalValue[i][t];
    }

    /**
     * Solves the knapsack problem using a non-recursive (iterative) bottom-up dynamic programming approach.
     * @param s The input string containing problem parameters.
     * @return A string representation of the selected items, total value, and total weight.
     */
    public static String nonRec(String s){
        // Time Complexity: O(nW), Space Complexity: O(nW) for the DP tables
        KnapsackDP ks = new KnapsackDP(s);

        // Populate the DP table iteratively
        for (int i = 0; i <= ks.num; i++) {
            for (int w = 0; w <= ks.targetWeight; w++) {
                if (i == 0 || w == 0) {
                    // Base case: no items or weight limit is 0
                    ks.totalValue[i][w] = 0;
                    ks.totalWeight[i][w] = 0;
                } else if (ks.weight[i] <= w) {
                    // If the current item fits in the remaining weight
                    int valueIncludingCurrent = ks.value[i] + ks.totalValue[i - 1][w - ks.weight[i]];
                    int valueExcludingCurrent = ks.totalValue[i - 1][w];

                    // Choose the better of including or not including the current item
                    if (valueIncludingCurrent > valueExcludingCurrent) {
                        ks.totalValue[i][w] = valueIncludingCurrent;
                        ks.totalWeight[i][w] = ks.weight[i] + ks.totalWeight[i - 1][w - ks.weight[i]];
                    } else {
                        ks.totalValue[i][w] = valueExcludingCurrent;
                        ks.totalWeight[i][w] = ks.totalWeight[i - 1][w];
                    }
                } else {
                    // Item doesn't fit, carry forward the previous item's values
                    ks.totalValue[i][w] = ks.totalValue[i - 1][w];
                    ks.totalWeight[i][w] = ks.totalWeight[i - 1][w];
                }
            }
        }

        // Reconstruct the list of items included in the optimal solution
        int[] included = new int[ks.num+1]; // Tracks inclusion (1) or exclusion (0) of items
        int outputValue = ks.totalValue[ks.num][ks.targetWeight];
        int outputWeight = 0;
        int capacity = ks.targetWeight;

        // Iterate in reverse to find which items are included
        for (int i = ks.num; i > 0; i--) {
            if (ks.totalValue[i][capacity] != ks.totalValue[i-1][capacity]) {
                included[i] = 1; // Item is included
                outputWeight += ks.weight[i]; // Add weight of the included item
                capacity -= ks.weight[i]; // Reduce remaining capacity
            }
        }

        // Build the output string
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= ks.num; i++) {
            sb.append(included[i]).append(", ");
        }
        sb.append("total value = ").append(outputValue).append(", total weight = ").append(outputWeight);

        return sb.toString();
    }
}