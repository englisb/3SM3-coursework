package lab5;

import java.util.Scanner;

public class KnapsackGreedy {
    public int n; // Number of items
    public int target; // The total weight capacity of the knapsack
    public int currWeight; // Current weight capacity (used during computation)
    public int[] value; // Stores the value of each item
    public int[] weight; // Stores the weight of each item
    public double[] ind; // Indicator of how much of each item is included (1 for fully included, 0 for not included, fraction for partially included)
    MaxHeap heap; // Max heap to prioritize items based on their value-to-weight ratio

    /**
     * Constructor that initializes the knapsack with given items and their weights and values.
     * @param input A string containing the number of items, the target weight, followed by value and weight of each item.
     */
    KnapsackGreedy(String input){
        Scanner str = new Scanner(input);
        n = str.nextInt(); // Read the number of items
        target = str.nextInt(); // Read the target weight
        currWeight = target; // Initialize currWeight with the total capacity

        value = new int[n + 1];
        weight = new int[n + 1];
        ind = new double[n + 1];
        
        // Read item values and weights, assuming 1-indexed input for easier heap management
        for (int i = 1; i < value.length && str.hasNext(); i++) {
            int val = str.nextInt();
            int w = str.nextInt();
            value[i] = val;
            weight[i] = w;
        }
        
        str.close();

        // Initialize the max heap with item values and weights to manage item selection
        heap = new MaxHeap(value, weight);
    }
    
    /**
     * Solves the fractional knapsack problem where items can be divided into smaller parts.
     * @param input A string containing the initial setup of the knapsack problem.
     * @return A string indicating which parts of each item are included, and the total value and weight.
     */
    public static String fractional(String input){
        KnapsackGreedy ks = new KnapsackGreedy(input);
        double totalValue = 0;
        double totalWeight = 0;

        // While there are items left and the knapsack has capacity
        while (!ks.heap.isEmpty() && ks.currWeight > 0) {
            int sMax = ks.heap.extractMaxIndex(); // Get item with the highest value-to-weight ratio
            if (ks.weight[sMax] <= ks.currWeight) { // If the item fits entirely
                ks.ind[sMax] = 1; // Fully include the item
                ks.currWeight -= ks.weight[sMax]; // Update the current weight capacity
                totalValue += ks.value[sMax]; // Add item's value to the total value
                totalWeight += ks.weight[sMax]; // Add item's weight to the total weight
            }
            else { // If only a part of the item fits
                double fraction = (double) ks.currWeight / ks.weight[sMax]; // Calculate the fraction that fits
                ks.ind[sMax] = fraction; // Include that fraction of the item
                totalValue += ks.value[sMax] * fraction; // Add the fractional value to the total value
                totalWeight += ks.currWeight; // Add the remaining capacity to the total weight
                ks.currWeight = 0; // Knapsack is now full
            }
        }

        // Construct the result string
        StringBuilder res = new StringBuilder();
        for (int i = 1; i < ks.ind.length; i++) {
            res.append(ks.ind[i]).append(", "); // Include fraction info for each item
        }

        // Append total value and weight to the result string
        res.append("total value = ").append(totalValue).append(", total weight = ").append(totalWeight);

        return res.toString();
    }

    /**
     * Solves the 0/1 knapsack problem using a greedy approach (without item fractioning).
     * @param input A string containing the initial setup of the knapsack problem.
     * @return A string indicating which items are included, and the total value and weight.
     */
    public static String greedy01(String input){
        KnapsackGreedy ks = new KnapsackGreedy(input);
        double totalValue = 0;
        double totalWeight = 0;

        // Similar to the fractional method but without allowing item fractioning
        while (!ks.heap.isEmpty()) {
            int sMax = ks.heap.extractMaxIndex(); // Get item with the highest value-to-weight ratio
            if (ks.weight[sMax] <= ks.currWeight) { // If the item fits entirely
                ks.ind[sMax] = 1; // Fully include the item
                ks.currWeight -= ks.weight[sMax]; // Update the current weight capacity
                totalValue += ks.value[sMax]; // Add item's value to the total value
                totalWeight += ks.weight[sMax]; // Add item's weight to the total weight
            } else {
                ks.ind[sMax] = 0; // Item not included, as partial inclusion is not allowed
            }
        }

        // Construct the result string
        StringBuilder res = new StringBuilder();
        for (int i = 1; i < ks.ind.length; i++) {
            res.append(ks.ind[i]).append(", "); // Include inclusion info for each item
        }

        // Append total value and weight to the result string
        res.append("total value = ").append(totalValue).append(", total weight = ").append(totalWeight);

        return res.toString();
    }
}