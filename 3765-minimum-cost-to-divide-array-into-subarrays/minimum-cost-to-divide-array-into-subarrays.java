
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            dp[l] = Long.MAX_VALUE;

            for (int r = l; r < n; r++) {

                long sumNums = preNums[r + 1];
                long sumCost = preCost[r + 1] - preCost[l];

                long current = sumNums * sumCost
                        + (long) k * (preCost[n] - preCost[l])
                        + dp[r + 1];

                dp[l] = Math.min(dp[l], current);
            }
        }

        return dp[0];
    }
}
