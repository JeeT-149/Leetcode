class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) return 0;

        int total = 0;

        // Pass 1: Upright pyramids (bottom-up), storing max height in-place
        for (int r = m - 2; r >= 0; r--) {
            int[] curr = grid[r];
            int[] below = grid[r + 1];
            for (int c = 1; c < n - 1; c++) {
                if (curr[c] == 1) {
                    int left = below[c - 1];
                    int mid = below[c];
                    int right = below[c + 1];
                    int minChild = left < mid ? left : mid;
                    if (right < minChild) minChild = right;

                    if (minChild > 0) {
                        curr[c] = minChild + 1;
                        total += minChild;
                    }
                }
            }
        }

        // Normalize grid back to binary 0/1 in-place
        for (int r = 0; r < m; r++) {
            int[] row = grid[r];
            for (int c = 0; c < n; c++) {
                if (row[c] > 1) {
                    row[c] = 1;
                }
            }
        }

        // Pass 2: Inverse pyramids (top-down), storing max height in-place
        for (int r = 1; r < m; r++) {
            int[] curr = grid[r];
            int[] above = grid[r - 1];
            for (int c = 1; c < n - 1; c++) {
                if (curr[c] == 1) {
                    int left = above[c - 1];
                    int mid = above[c];
                    int right = above[c + 1];
                    int minParent = left < mid ? left : mid;
                    if (right < minParent) minParent = right;

                    if (minParent > 0) {
                        curr[c] = minParent + 1;
                        total += minParent;
                    }
                }
            }
        }

        return total;
    }
}