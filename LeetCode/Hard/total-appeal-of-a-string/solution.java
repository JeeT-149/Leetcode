class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        for (int i = 0; i<26; i++){
            last[i]=-1;
        }
        long total = 0L;
        long cur = 0L;
        int n = s.length();
        for (int i = 0; i<n; i++){
            int c = s.charAt(i) - 'a';
            cur += i - last[c];
            last[c] = i;
            total += cur;
        }
        return total;
    }
}