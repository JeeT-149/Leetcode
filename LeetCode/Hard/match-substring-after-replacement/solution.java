class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        long[] mask = new long[128];
        for (int c = 0; c < 128; c++) {
            mask[c] = 1L << (c & 63);
        }
        for (int i = 0; i < mappings.length; i++) {
            char oldC = mappings[i][0];
            char newC = mappings[i][1];
            mask[oldC] |= 1L << (newC & 63);
        }

        char[] sArr = s.toCharArray();
        char[] subArr = sub.toCharArray();
        int n = sArr.length;
        int m = subArr.length;
        int limit = n - m;

        for (int i = 0; i <= limit; i++) {
            int j = 0;
            while (j < m && (mask[subArr[j]] & (1L << (sArr[i + j] & 63))) != 0L) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }

        return false;
    }
}