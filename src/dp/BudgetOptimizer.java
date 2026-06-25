package dp;

public class BudgetOptimizer {

    public static int optimize(
            int budget,
            int[] cost,
            int[] value
    ) {

        int n = cost.length;

        int[][] dp =
                new int[n + 1][budget + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 0; w <= budget; w++) {

                if (cost[i - 1] <= w) {

                    dp[i][w] = Math.max(
                            value[i - 1]
                                    + dp[i - 1][w - cost[i - 1]],

                            dp[i - 1][w]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][budget];
    }
}