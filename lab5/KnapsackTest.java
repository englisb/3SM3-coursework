package lab5;

public class KnapsackTest {
    public static void main( String[] args) {
		
		String s1= "4 8 7 10 2 3 1 5 9 2";
		System.out.println("Input: " + s1);
		
		System.out.println();
		System.out.println("Solution using recursion with memoization:");
		System.out.println(KnapsackDP.recMemo(s1));
		System.out.println("Expected solution using recursion with memoization:");
		System.out.println("0, 1, 0, 1, total value = 11, total weight = 5");
		
		System.out.println();
		System.out.println("Solution based on bottom-up dynamic programming:");
		System.out.println(KnapsackDP.nonRec(s1));
		System.out.println("Expected solution based on bottom-up dynamic programming:");
		System.out.println("0, 1, 0, 1, total value = 11, total weight = 5");
		
		System.out.println();
		System.out.println("Solution to the fractional variant:");
		System.out.println(KnapsackGreedy.fractional(s1));
		System.out.println("Expected solution based on bottom-up dynamic programming:");
		System.out.println("0.00, 1.00, 0.60, 1.00, total value = 11, total weight = 8");
		
		System.out.println();
		System.out.println("Result of the greedy algorithm for the 0-1 variant:");
		System.out.println(KnapsackGreedy.greedy01(s1));
		System.out.println("Expected result of the greedy algorithm for the 0-1 variant:");
		System.out.println("0, 1, 0, 1, total value = 11, total weight = 5");
		
		String s2= "1 8 7 3";
		System.out.println();
		System.out.println("Input: " + s2);
		
		System.out.println();
		System.out.println("Solution using recursion with memoization:");
		System.out.println(KnapsackDP.recMemo(s2));
		System.out.println("Expected solution using recursion with memoization:");
		System.out.println("1, total value = 7, total weight = 3");
		
		System.out.println();
		System.out.println("Solution based on bottom-up dynamic programming:");
		System.out.println(KnapsackDP.nonRec(s2));
		System.out.println("Expected solution based on bottom-up dynamic programming:");
		System.out.println("1, total value = 7, total weight = 3");
		
		System.out.println();
		System.out.println("Solution to the fractional variant:");
		System.out.println(KnapsackGreedy.fractional(s2));
		System.out.println("Expected solution to the fractional variant:");
		System.out.println("1.00, total value = 7, total weight = 3");
		
		System.out.println();
		System.out.println("Result of the greedy algorithm for the 0-1 variant:");
		System.out.println(KnapsackGreedy.greedy01(s2));
		System.out.println("Expected result of the greedy algorithm for the 0-1 variant:");
		System.out.println("1, total value = 7, total weight = 3");
		
		String s3= "5 12 9 10 1 4 5 6 5 6 1 5";
		System.out.println();
		System.out.println("Input: " + s3);
		
		System.out.println();
		System.out.println("Solution using recursion with memoization:");
		System.out.println(KnapsackDP.recMemo(s3));
		System.out.println("Expected solution using recursion with memoization:");
		System.out.println("0, 0, 1, 1, 0, total value = 10, total weight = 12");
		
		System.out.println();
		System.out.println("Solution based on bottom-up dynamic programming:");
		System.out.println(KnapsackDP.nonRec(s3));
		System.out.println("Expected solution based on bottom-up dynamic programming:");
		System.out.println("0, 0, 1, 1, 0, total value = 10, total weight = 12");
		
		System.out.println();
		System.out.println("Solution to the fractional variant:");
		System.out.println(KnapsackGreedy.fractional(s3));
		System.out.println("Expected solution to the fractional variant:");
		System.out.println("1.00, 0.00, 0.33, 0.00, 0.00, total value = 10, total weight = 12");

		System.out.println();
		System.out.println("Result of the greedy algorithm for the 0-1 variant:");
		System.out.println(KnapsackGreedy.greedy01(s3));
		System.out.println("Expected result of the greedy algorithm for the 0-1 variant:");
		System.out.println("1, 0, 0, 0, 0, total value = 9, total weight = 10");

		String s4 = "10 50 45 5 40 10 35 15 30 20 25 25 20 30 15 35 10 40 5 45 1 50";
		System.out.println();
		System.out.println("Input: " + s4);

		System.out.println();
		System.out.println("Result of the greedy 0-1 algorithm with an optimal solution:");
		System.out.println(KnapsackGreedy.greedy01(s4));
		System.out.println("Expected optimal solution:");
		System.out.println(KnapsackDP.recMemo(s4));

		String s5 = "10 50 24 15 30 40 12 10 40 25 10 30 2 2 1 1 60 10 100 5 3 1 4 1";
		System.out.println();
		System.out.println("Input: " + s5);

		System.out.println();
		System.out.println("Result of the greedy 0-1 algorithm with a suboptimal solution:");
		System.out.println(KnapsackGreedy.greedy01(s5));
		System.out.println("Expected optimal solution:");
		System.out.println(KnapsackDP.nonRec(s5));

		String s6 = "10 50 60 30 50 25 40 20 30 15 20 10 10 5 5 40 4 45 3 50 2 55";
		System.out.println();
		System.out.println("Input: " + s6);
		
		System.out.println();
		System.out.println("Result of the greedy 0-1 algorithm's optimal solution using all available target weight:");
		System.out.println(KnapsackGreedy.greedy01(s6));
		System.out.println("Expected solution:");
		System.out.println(KnapsackDP.nonRec(s6));
		
		String s7 = "10 50 15 5 10 10 20 15 25 20 35 25 45 30 55 35 5 8 15 9 25 12 35 10";
		System.out.println();
		System.out.println("Input: " + s7);

		System.out.println();
		System.out.println("Result of the greedy 0-1 algorithm's optimal solution not using all available target weight:");
		System.out.println(KnapsackGreedy.greedy01(s7));
		System.out.println("Expected solution:");
		System.out.println(KnapsackDP.nonRec(s7));
	}
}
