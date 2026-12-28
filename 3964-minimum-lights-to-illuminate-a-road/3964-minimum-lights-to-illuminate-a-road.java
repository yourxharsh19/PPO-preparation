class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        boolean[] v = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            v[i] = cur > 0;
        }
        int ans = 0;
        int i = 0;
        while (i < n) {
            if (v[i]) {
                i++;
                continue;
            }
            int bulbPos = Math.min(i + 1, n - 1);
            int coverEnd = Math.min(n - 1, bulbPos + 1);
            ans++;
            i = coverEnd + 1;
        }
        return ans; 
    }
}