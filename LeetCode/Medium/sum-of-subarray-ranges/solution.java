class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0L;
        int[] stack = new int[n+1];
        int top = -1;
        for (int i = 0; i<= n ; i++){
            while (top>=0 && (i==n || nums[stack[top]] >= nums[i])){
                int mid = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                sum -= (long) nums[mid] * (mid-left) * (i-mid);
            }
            stack[++top]=i;
        }
        top = -1;
        for (int i = 0; i<= n ; i++){
            while (top>=0 && (i==n || nums[stack[top]] <= nums[i])){
                int mid = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                sum += (long) nums[mid] * (mid-left) * (i-mid);
            }
            stack[++top]=i;
        }
        return sum;
    }
}