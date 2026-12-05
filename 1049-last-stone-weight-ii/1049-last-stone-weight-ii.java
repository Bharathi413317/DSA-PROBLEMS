
class Solution {
    public int lastStoneWeightII(int[] stones) {

        int n = stones.length;

        int totalsum = 0;

        for (int i = 0; i < n; i++) {
            totalsum += stones[i];
        }

        boolean[][] dp = new boolean[n][totalsum + 1];

        for (int i = 0; i < n; i++) {
            dp[i][0] = true;
        }

        if (stones[0] <= totalsum) {
            dp[0][stones[0]] = true;
        }

        for (int ind = 1; ind < n; ind++) {
            for (int target = 1; target <= totalsum; target++) {

                boolean notTake = dp[ind - 1][target];

                boolean take = false;

                if (stones[ind] <= target) {
                    take = dp[ind - 1][target - stones[ind]];
                }

                dp[ind][target] = take || notTake;
            }
        }

        int mini = Integer.MAX_VALUE;

        for (int s1 = 0; s1 <= totalsum / 2; s1++) {
            if (dp[n - 1][s1]) {
                int s2 = totalsum - s1;

                mini = Math.min(mini, Math.abs(s2 - s1));
            }
        }

        return mini;
    }
}
