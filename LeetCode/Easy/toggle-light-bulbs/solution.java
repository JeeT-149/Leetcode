class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        long low = 0L;
        long high = 0L;
        for (int i = 0; i<bulbs.size() ; i++){
            int b = bulbs.get(i);
            if (b<= 64){
                low ^= 1L << (b-1);
            }else{
                high ^= 1L << (b-65);
            }
        }
        int count = Long.bitCount(low) + Long.bitCount(high);
        List<Integer> ans = new ArrayList<>(count);
        while (low != 0L){
            int tz = Long.numberOfTrailingZeros(low);
            ans.add(tz+1);
            low &= low -1;
        }
        while (high != 0L){
            int tz = Long.numberOfTrailingZeros(high);
            ans.add(tz+65);
            high &= high -1;
        }
        return ans;
    }
}