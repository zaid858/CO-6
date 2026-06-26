import java.util.*;

public class IncomeTaxSubsetSum {

    static boolean subsetSum(int[] items, int target) {

        int n = items.length;

        boolean[][] dp = new boolean[n + 1][target + 1];

        // Empty subset sums to 0
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        for (int i = 1; i <= n; i++) {

            for (int s = 1; s <= target; s++) {

                // Skip current item
                dp[i][s] = dp[i - 1][s];

                // Include current item
                if (items[i - 1] <= s) {
                    dp[i][s] = dp[i][s]
                            || dp[i - 1][s - items[i - 1]];
                }
            }
        }

        if (!dp[n][target]) {
            return false;
        }

        System.out.println("\nValid Subset Found:");

        int sum = target;
        List<Integer> subset = new ArrayList<>();

        for (int i = n; i > 0; i--) {

            if (!dp[i - 1][sum]) {

                subset.add(items[i - 1]);
                sum -= items[i - 1];
            }
        }

        Collections.reverse(subset);

        int total = 0;

        for (int value : subset) {
            System.out.println("₹" + value);
            total += value;
        }

        System.out.println("Total = ₹" + total);

        return true;
    }

    // Space Optimized Version
    static boolean subsetSum1D(int[] items, int target) {

        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        for (int item : items) {

            for (int s = target; s >= item; s--) {

                dp[s] = dp[s] || dp[s - item];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {

        int[] deductions = {
                50000,
                30000,
                25000,
                15000,
                12000,
                8000,
                5000
        };

        int target = 100000;

        System.out.println("=== Income Tax Deduction Optimization ===");
        System.out.println("Target Amount = ₹100000");

        boolean exists = subsetSum(deductions, target);

        System.out.println("\nSubset Exists = " + exists);

        boolean exists1D = subsetSum1D(deductions, target);

        System.out.println("1D DP Result = " + exists1D);

        System.out.println("\nTime Complexity = O(n × target)");
        System.out.println("Space Complexity = O(n × target)");

        System.out.println("\nProgram completed successfully.");
    }
}