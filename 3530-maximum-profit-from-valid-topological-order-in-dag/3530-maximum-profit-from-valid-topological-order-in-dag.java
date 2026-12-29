
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int size = 1 << n;

        // Store prerequisites of each node
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        // dp[mask] = maximum profit for selected nodes
        int[] dp = new int[size];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        // Try every possible subset
        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Next position
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Already selected
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check if all prerequisites are completed
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(
                        dp[newMask], profit
                    );
                }
            }
        }

        return dp[size - 1];
    }
}
