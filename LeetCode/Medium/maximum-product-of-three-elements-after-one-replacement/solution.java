class Solution {
    public long maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;
        for (int x : nums){
            int abs = x < 0 ? -x : x;
            if (abs > max1){
                max2 = max1;
                max1 = abs;
            }else if (abs > max2){
                max2 = abs;
            }
        }
        return (long) max1 * max2 * 100000L;
    }
}