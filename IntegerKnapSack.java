import java.util.Scanner;

public class IntegerKnapSack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of items
        System.out.print("Enter the number of items: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of items must be positive.");
            sc.close();
            return;
        }

        // Input maximum capacity
        System.out.print("Enter the maximum capacity of the knapsack: ");
        int W = sc.nextInt();
        if (W < 0) {
            System.out.println("Capacity cannot be negative.");
            sc.close();
            return;
        }

        int[] weights = new int[n];
        int[] values = new int[n];

        // Input weights
        System.out.println("Enter the weights of the items:");
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
            if (weights[i] <= 0) {
                System.out.println("Weight must be positive.");
                sc.close();
                return;
            }
        }

        // Input values
        System.out.println("Enter the values of the items:");
        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
            if (values[i] < 0) {
                System.out.println("Value cannot be negative.");
                sc.close();
                return;
            }
        }

        // Compute maximum profit using DP
        int maxProfit = knapsackDP(weights, values, n, W);
        System.out.println("\nMaximum profit: " + maxProfit);

        sc.close();
    }

    // Dynamic Programming implementation of 0/1 Knapsack
    public static int knapsackDP(int[] weights, int[] values, int n, int W) {
        int[][] dp = new int[n + 1][W + 1];

        // Build DP table
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        values[i - 1] + dp[i - 1][w - weights[i - 1]]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Print DP table
        System.out.println("\nDP Table:");
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                System.out.print(dp[i][w] + " ");
            }
            System.out.println();
        }

        return dp[n][W];
    }
}
