package lab5;

import java.util.Scanner;

/**
 * KnapsackGreedy
 */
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
        int sMax;
        String res = "";

        while (!ks.heap.isEmpty()) {
            sMax = ks.heap.extractMaxIndex();

            if (ks.currWeight == 0) {
                ks.ind[sMax] = 0;
            }

            else if (ks.currWeight - ks.value[sMax] >= 0) {
                ks.ind[sMax] = 1;
                ks.currWeight -= ks.value[sMax];
            }
            else{
                ks.ind[sMax] = (double) ks.currWeight / ks.value[sMax];
                ks.currWeight = 0;
            }
        }

        for (int i = 1; i < ks.ind.length; i++) {
            res += String.valueOf(ks.ind[i]) + ", ";
        }
        
        return res;
    }


    public static String greedy01(String input){
        KnapsackGreedy ks = new KnapsackGreedy(input);
        int sMax;
        String res = "";

        while (!ks.heap.isEmpty()) {
            sMax = ks.heap.extractMaxIndex();

            if (ks.currWeight == 0) {
                ks.ind[sMax] = 0;
            }

            else if (ks.currWeight - ks.value[sMax] >= 0) {
                ks.ind[sMax] = 1;
                ks.currWeight -= ks.value[sMax];
            }
            else{
                ks.ind[sMax] = 0;
            }
        }

        for (int i = 1; i < ks.ind.length; i++) {
            res += String.valueOf(ks.ind[i]) + ", ";
        }
        
        return res;
    }
}
