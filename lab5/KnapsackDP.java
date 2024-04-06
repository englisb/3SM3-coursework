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
        x = new int[num + 1][targetWeight + 1];

        for (int i = 1; i <= num && str.hasNext(); i++) {
            value[i] = str.nextInt();
            weight[i] = str.nextInt();
        }

        for (int i = 0; i < totalValue.length; i++) {
            for (int j = 0; j < totalValue[i].length; j++) {
                totalValue[i][j] = -1;
            }
        }

        str.close();
    }

    public static String recMemo(String s) {
        KnapsackDP ks = new KnapsackDP(s);
        ks.memoize(ks.num, ks.targetWeight);

        // Reconstruct the solution from the x array
        StringBuilder itemsIncluded = new StringBuilder();
        int t = ks.targetWeight;
        for (int i = ks.num; i > 0; i--) {
            itemsIncluded.insert(0, String.valueOf(ks.x[i][t]) + ", ");
            if (ks.x[i][t] == 1) {
                t -= ks.weight[i];
            }
        }

        // Return the formatted solution string
        return itemsIncluded + "total value = " + ks.totalValue[ks.num][ks.targetWeight] + ", total weight = " + ks.totalWeight[ks.num][ks.targetWeight];
    }

    private int memoize(int i, int t) {
        if (i == 0 || t == 0) {         //base case where the subproblem solution is the empty set
            x[i][t] = 0;                //i=0 is considered there are 0 items left to process, t=0 is when the bag's remaining weight is 0 (full bag)
            return 0;
        }
        if (totalValue[i][t] != -1) {   //if [i][t] is already explored we do not need to call memoize()
            return totalValue[i][t];
        }
        if (weight[i] > t) {            //if the weight of the current item is too large it will not be included; explore the item previous to it
            x[i][t] = 0;                //x acts like ind[], so x[i][t] = 0 means we're not including item i in the t subproblem
            totalValue[i][t] = memoize(i - 1, t);
        }
        else {                                        //the current item can be included in the subproblem solution
            int valueExcluding = memoize(i - 1, t);     //the subproblem solution value in the row above
            int valueIncluding = value[i] + memoize(i - 1, t - weight[i]);      //the subproblem solution when the current item's weight and value is included

            if (valueIncluding > valueExcluding) {          //if the solution with the current item is more optimal
                x[i][t] = 1;                                //include it and update the value table
                totalValue[i][t] = valueIncluding;
                totalWeight[i][t] = weight[i] + totalWeight[i-1][t - weight[i]]; // Update the weight for including the item
            } else {
                x[i][t] = 0;                                //if not exclude it and keep the prior value
                totalValue[i][t] = valueExcluding;
                totalWeight[i][t] = totalWeight[i-1][t]; // Carry over the weight from excluding the item
            }
        }
        return totalValue[i][t];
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


        int[] included = new int[ks.num+1]; // 1 or 0 for included or not
        int outputValue = ks.totalValue[ks.num][ks.targetWeight];
        int outputWeight = 0;
        int capacity = ks.targetWeight;

        for (int i = ks.num; i > 0; i--) {
            // Item is included if totalValue[i][w] is not equal to totalValue[i-1][w]
            if (ks.totalValue[i][capacity] != ks.totalValue[i-1][capacity]) {
                included[i] = 1; // Mark the item as included
                outputWeight += ks.weight[i]; // Add the item's weight to the output weight
                capacity -= ks.weight[i]; // Decrease the remaining capacity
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