class Solution {
    private static final int OFFSET = 1000;
    private char[] a;
    private char[] b;
    private int n1;
    private int n2;
    private long[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        n1 = a.length;
        n2 = b.length;
        visited = new long[n1 + 1][n2 + 1][32];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int idx = diff + OFFSET;
        int word = idx >>> 6;
        long bit = 1L << (idx & 63);
        if ((visited[i][j][word] & bit) != 0L) {
            return false;
        }
        visited[i][j][word] |= bit;

        // Expand digit run in s1 when diff <= 0
        if (i < n1 && a[i] <= '9') {
            if (diff <= 0) {
                int num = 0;
                for (int k = i; k < n1 && a[k] <= '9'; k++) {
                    num = num * 10 + (a[k] - '0');
                    if (dfs(k + 1, j, diff + num)) {
                        return true;
                    }
                }
            }
            // If diff > 0, we wait for s2 to reduce diff
        }

        // Expand digit run in s2 when diff >= 0
        if (j < n2 && b[j] <= '9') {
            if (diff >= 0) {
                int num = 0;
                for (int k = j; k < n2 && b[k] <= '9'; k++) {
                    num = num * 10 + (b[k] - '0');
                    if (dfs(i, k + 1, diff - num)) {
                        return true;
                    }
                }
            }
        }

        // Match or consume letters
        if (diff == 0) {
            if (i < n1 && j < n2 && a[i] > '9' && b[j] > '9' && a[i] == b[j]) {
                return dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < n2 && b[j] > '9') {
                return dfs(i, j + 1, diff - 1);
            }
        } else {
            if (i < n1 && a[i] > '9') {
                return dfs(i + 1, j, diff + 1);
            }
        }

        return false;
    }
}