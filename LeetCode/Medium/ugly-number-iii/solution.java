class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a;
        long lb = b;
        long lc = c;
        long ab = (la / gcd(la, lb)) * lb;
        long bc = (lb / gcd(lb, lc)) * lc;
        long ac = (la / gcd(la, lc)) * lc;
        long abc = (ab / gcd(ab, lc)) * lc;
        long low = 1L;
        long high = 2000000000L;
        while (low < high){
            long mid = low + ((high-low) >>> 1);
            long count = (mid / la) + (mid / lb) + (mid / lc)
                       - (mid / ab) - (mid / bc) - (mid / ac)
                       + (mid / abc);
            if (count < n){
                low = mid + 1L;
            }else{
                high = mid;
            }
        }
        return (int) low;
    }
    private long gcd (long a, long b){
        while (b != 0L){
            long t = a%b;
            a=b;
            b=t;
        }
        return a;
    }
}