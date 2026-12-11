class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int n = s.length(), m = t.length();
        if (n > m) return false;
        int[] left = new int[m + 1];
        int p = 0;
        for (int i = 0; i < m; i++) {
            if (p < n && s.charAt(p) == t.charAt(i)) {
                p++;
            }
            left[i + 1] = p;
        }
        if (left[m] == n) return true;
        int[] right = new int[m + 1];
        p = n - 1;
        right[m] = n;
        for (int i = m - 1; i >= 0; i--) {
            if (p >= 0 && s.charAt(p) == t.charAt(i)) {
                p--;
            }
            right[i] = p + 1;
        }
        for (int i = 0; i < m; i++) {
            int matchedLeft = left[i];
            int matchedRight = right[i + 1];
            if (matchedLeft < n && matchedLeft + 1 >= matchedRight) {
                return true;
            }
        }
        return false;
    }
}