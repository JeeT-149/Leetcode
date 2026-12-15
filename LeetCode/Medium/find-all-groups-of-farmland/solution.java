class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        int maxGroups = (m * n + 1) >>> 1;
        long[] packed = new long[maxGroups];
        int count = 0;

        for (int r = 0; r < m; r++) {
            int[] row = land[r];
            for (int c = 0; c < n; c++) {
                if (row[c] == 0 || (r > 0 && land[r - 1][c] == 1) || (c > 0 && row[c - 1] == 1)) {
                    continue;
                }

                int r2 = r;
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                    r2++;
                }

                int c2 = c;
                while (c2 + 1 < n && row[c2 + 1] == 1) {
                    c2++;
                }

                packed[count++] = ((long) r << 48) | ((long) c << 32) | ((long) r2 << 16) | (long) c2;
                c = c2;
            }
        }

        int[][] ans = new int[count][4];
        for (int i = 0; i < count; i++) {
            long val = packed[i];
            int[] entry = ans[i];
            entry[0] = (int) (val >>> 48);
            entry[1] = (int) ((val >>> 32) & 0xFFFFL);
            entry[2] = (int) ((val >>> 16) & 0xFFFFL);
            entry[3] = (int) (val & 0xFFFFL);
        }

        return ans;
    }
}