class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefnum = new long[n+1];
        long[] prefcost = new long[n+1];
        for (int i = 0 ; i<n; i++){
            prefnum[i+1]= prefnum[i]+nums[i];
            prefcost[i+1]= prefcost[i]+cost[i];
        }
        long totalcost = prefcost[n];
        long klong = k;
        long[] dp = new long[n+1];
        for (int r = 1; r<=n; r++){
            long pr = prefnum[r];
            long cr = prefcost[r];
            long best = Long.MAX_VALUE;
            for (int l =0; l<r; l++){
                long cprev = prefcost[l];
                long candidate = dp[l]+pr * (cr-cprev) + klong * (totalcost - cprev);
                if (candidate < best){
                    best = candidate;
                }
            }
            dp[r]=best;
        }
        return dp[n];
    }
}