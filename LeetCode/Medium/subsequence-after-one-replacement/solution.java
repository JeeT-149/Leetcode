class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;
        if (n == 1) return true;

        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (j < m && t.charAt(j) != c) {
                j++;
            }
            if (j < m) {
                pref[i] = j;
                j++;
            } else {
                while (i < n) {
                    pref[i++] = m;
                }
                break;
            }
        }

        if (pref[n - 1] < m) return true;

        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char c = s.charAt(i);
            while (j >= 0 && t.charAt(j) != c) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                while (i >= 0) {
                    suff[i--] = -1;
                }
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            int leftIdx = (i == 0) ? -1 : pref[i - 1];
            if (leftIdx == m) break;

            int rightIdx = (i == n - 1) ? m : suff[i + 1];
            if (leftIdx + 1 < rightIdx) {
                return true;
            }
        }

        return false;
    }
}