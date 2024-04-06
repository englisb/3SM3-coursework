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
        //splits input string at spaces to create array of integers
        //then subtracts 2 from the length (n and target)
        //then divides that by 2 to account for 2 integers (v and w) per item
        //result is number of items
        //+ 1 is to 1-index the array
        value = new int[(input.split(" ").length - 2) / 2 + 1];
        weight = new int[(input.split(" ").length - 2) / 2 + 1];
        
        int val, w;

        Scanner str = new Scanner(input);
        num = str.nextInt(); // Read the number of items
        targetWeight = str.nextInt(); // Read the target weight

        for (int i = 1; i <= value.length && str.hasNext(); i++) {
            val = str.nextInt();
            w = str.nextInt();
            value[i] = val;
            weight[i] = w;
        }
        
        str.close();
    }

    public static String recMemo(String s){
        String res = "";
        KnapsackDP ks = new KnapsackDP(s);
        int dynamicWeight, aboveWeight;

        for (int i = 0; i < ks.num; i++) {
            for (int w = 0; w <= ks.targetWeight; w++) {
                if (i == 0 || w == 0) {
                    ks.totalValue[i][w] = 0;
                    ks.totalWeight[i][w] = 0;
                } else if (ks.weight[i] <= w) {
                    dynamicWeight = ks.value[i] + ks.totalValue[i - 1][w - ks.weight[i]];
                    aboveWeight = ks.totalValue[i-1][w];
                    ks.totalValue[i][w] = dynamicWeight > aboveWeight? dynamicWeight : aboveWeight;
                } else {
                    ks.totalValue[i][w] = ks.totalValue[i-1][w];
                }
            }
        }


        return res;
    }

    public static String nonRec(String s){
        String res = "";
        KnapsackGreedy ks = new KnapsackGreedy(s);

        return res;
    }
}