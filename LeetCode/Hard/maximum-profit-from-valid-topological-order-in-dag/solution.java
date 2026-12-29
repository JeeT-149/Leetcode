class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0){
            Arrays.sort(score);
            int total = 0;
            for (int i = 0; i<n; i++){
                total += score[i]*(i+1);
            }
            return total;
        }
        int[] need = new int[n];
        for (int[] e : edges){
            need[e[1]] |= 1<<e[0];
        }
        int full = 1 << n;
        int[] dp = new int[full];
        Arrays.fill(dp, -1);
        dp[0]=0;
        for (int mask = 0; mask<full; mask++){
            int curr = dp[mask];
            if (curr == -1) continue;
            int pos = Integer.bitCount(mask)+1;
            int avail = ((full-1) ^ mask);
            while (avail != 0){
                int bit = avail & -avail;
                int i = Integer.numberOfTrailingZeros(bit);
                avail ^= bit;
                if ((mask & need[i]) == need[i]){
                    int netmask = mask | bit;
                    int val = curr + score[i] * pos;
                    if (val>dp[netmask]){
                        dp[netmask]=val;
                    }
                }
            }
        }
        return dp[full-1];
    }
}