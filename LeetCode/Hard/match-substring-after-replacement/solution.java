class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        long[] lowMask = new long[128];
        long[] highMask = new long[128];

        for (int c = 0; c < 64; c++) {
            lowMask[c] = 1L << c;
        }
        for (int c = 64; c < 128; c++) {
            highMask[c] = 1L << c;
        }

        for (int i = 0; i < mappings.length; i++) {
            char oldC = mappings[i][0];
            char newC = mappings[i][1];
            if (newC < 64) {
                lowMask[oldC] |= 1L << newC;
            } else {
                highMask[oldC] |= 1L << newC;
            }
        }

        char[] sArr = s.toCharArray();
        char[] subArr = sub.toCharArray();
        int n = sArr.length;
        int m = subArr.length;
        int limit = n - m;

        for (int i = 0; i <= limit; i++) {
            int j = 0;
            while (j < m) {
                char sc = sArr[i + j];
                char subc = subArr[j];
                long word = sc < 64 ? lowMask[subc] : highMask[subc];
                if ((word & (1L << sc)) == 0L) {
                    break;
                }
                j++;
            }
            if (j == m) {
                return true;
            }
        }

        return false;
    }
}