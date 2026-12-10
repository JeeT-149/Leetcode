class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1000001];
        for (int i = 0; i< nums.length ; i++){
            pos[nums[i]]=i;
        }
        for (int i = 0; i< operations.length; i++){
            int oldval = operations[i][0];
            int newval = operations[i][1];
            int idx = pos[oldval];
            nums[idx]= newval;
            pos[newval]=idx;
        }
        return nums;
    }
}