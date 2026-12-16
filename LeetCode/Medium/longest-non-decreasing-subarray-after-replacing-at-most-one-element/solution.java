class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int prev2keep = 1;
        int prevkeep = nums[1] >= nums[0] ? 2 : 1;
        int prevreplacedprev = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            int curr = nums[i];
            int prev = nums[i - 1];
            int prev2 = nums[i - 2];

            int keep = (curr >= prev) ? (prevkeep + 1) : 1;
            int replacedprev = (curr >= prev) ? (prevreplacedprev + 1) : 2;

            if (curr >= prev2 || (prev2keep == 1 && curr >= prev)) {
                int bridge = prev2keep + 2;
                if (bridge > replacedprev) {
                    replacedprev = bridge;
                }
            }

            int replacedcurr = prevkeep + 1;

            int best = keep > replacedprev ? keep : replacedprev;
            if (replacedcurr > best) {
                best = replacedcurr;
            }
            if (best > ans) {
                ans = best;
            }

            prev2keep = prevkeep;
            prevkeep = keep;
            prevreplacedprev = replacedprev;
        }

        return ans;
    }
}