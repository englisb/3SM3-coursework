package lab5;

import java.util.Scanner;

public class KnapsackGreedy {
    public int n;
    public int target, currWeight;
    public int[] value, weight;
    public double[] ind;
    MaxHeap heap;

    KnapsackGreedy(String input){
        //splits input string at spaces to create array of integers
        //then subtracts 2 from the length (n and target)
        //then divides that by 2 to account for 2 integers (v and w) per item
        //result is number of items
        //+ 1 is to 1-index the array
        value = new int[(input.split(" ").length - 2) / 2 + 1];
        weight = new int[(input.split(" ").length - 2) / 2 + 1];
        ind = new double[(input.split(" ").length - 2) / 2 + 1];
        
        int val, w;

        Scanner str = new Scanner(input);
        n = str.nextInt(); // Read the number of items
        target = str.nextInt(); // Read the target weight
        currWeight = target;

        for (int i = 1; i <= value.length && str.hasNext(); i++) {
            val = str.nextInt();
            w = str.nextInt();
            value[i] = val;
            weight[i] = w;
        }
        
        str.close();

        heap = new MaxHeap(value, weight);
    }
    
    public static String fractional(String input){
        KnapsackGreedy ks = new KnapsackGreedy(input);
        int totalValue = 0;
        int totalWeight = 0;

        while (!ks.heap.isEmpty() && ks.currWeight > 0) {
            int sMax = ks.heap.extractMaxIndex();
            if (ks.weight[sMax] <= ks.currWeight) {
                ks.ind[sMax] = 1;
                ks.currWeight -= ks.weight[sMax];
                totalValue += ks.value[sMax];
                totalWeight += ks.weight[sMax];
            } else {
                double fraction = (double) ks.currWeight / ks.weight[sMax];
                ks.ind[sMax] = fraction;
                totalValue += ks.value[sMax] * fraction;
                totalWeight += ks.currWeight;
                ks.currWeight = 0;
            }
        }

        // Construct output
        StringBuilder res = new StringBuilder();
        for (int i = 1; i < ks.ind.length; i++) {
            res.append(String.format("%.2f", ks.ind[i])).append(", ");
        }

        // Append total value and weight
        res.append(String.format("total value = %d, total weight = %d", totalValue, totalWeight));

        return res.toString();
    }


    public static String greedy01(String input){
        KnapsackGreedy ks = new KnapsackGreedy(input);
        int totalValue = 0;
        int totalWeight = 0;

        while (!ks.heap.isEmpty()) {
            int sMax = ks.heap.extractMaxIndex();
            if (ks.weight[sMax] <= ks.currWeight) {
                ks.ind[sMax] = 1;
                ks.currWeight -= ks.weight[sMax];
                totalValue += ks.value[sMax];
                totalWeight += ks.weight[sMax];
            } else {
                ks.ind[sMax] = 0; // Not included, no fractional part
            }
        }

        // Construct output at the end
        StringBuilder res = new StringBuilder();
        for (int i = 1; i < ks.ind.length; i++) {
            res.append((int) ks.ind[i]).append(", ");
        }

        // Append total value and weight
        res.delete(res.length() - 2, res.length())
           .append(String.format(", total value = %d, total weight = %d", totalValue, totalWeight));

        return res.toString();
    }
}
