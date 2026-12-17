class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;
        int[] left = new int[n];
        left[0]=1;
        left[1]=2;
        int ans = 3;
        for (int i = 2; i<n; i++){
            if ((long) nums[i]- nums[i-1] == (long) nums[i-1] - nums[i-2] ){
                left[i]=left[i-1]+1;

            }else{
                left[i]=2;
            }
            int ext = left[i]<n ? left[i]+1 : n;
            if (ext>ans){
                ans = ext;
            }
        }
        int[] right = new int[n];
        right[n-1] = 1;
        right[n-2] = 2;
        for (int i = n-3; i>= 0; i--){
            if ((long) nums[i+1] - nums[i]== (long) nums[i+2] - nums[i+1]){
                right[i] = right[i+1]+1;
            }else{
                right[i]=2;
            }
        }
        for (int i = 1; i<n-1; i++){
            long diffsum = (long) nums[i+1] - nums[i-1];
            if ((diffsum & 1L) != 0L){
                continue;
            }
            long d = diffsum>> 1;
            int leftlen = 1;
            if (i>= 2 && (long) nums[i-1] -nums[i-2] ==d){
                leftlen = left[i-1];
            }
            int rightlen = 1;
            if (i+2 < n && (long)nums[i+2] -nums[i+1] == d){
                rightlen = right[i+1];
            }
            int merged = leftlen + 1 + rightlen;
            if(merged > ans){
                ans = merged;
            }
        }
        return ans;
    }
}