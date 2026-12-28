public class L3964_Minimum_Lights_to_Illuminate_a_Road {
    // Using Difference Array and Greedy
    // Intuition: Use a difference array `d` to mark all ranges [i - v, i + v] covered by existing lights.
    // While taking the prefix sum `s` of `d`, any position with `s == 0` is uncovered.
    // Each new light covers 3 consecutive positions, so a contiguous uncovered block of length `cnt`
    // needs ceil(cnt / 3) = (cnt + 2) / 3 additional lights.
    // Time Complexity: O(n) — one pass to populate the difference array and one pass to compute prefix sums.
    // Space Complexity: O(n) — for the difference array `d` of size n.
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                d[l]++;
                if (r + 1 < n) {
                    d[r + 1]--;
                }
            }
        }
        int s = 0, cnt = 0, ans = 0;
        for (int x : d) {
            s += x;
            if (s == 0) {
                cnt++;
            } else {
                ans += (cnt + 2) / 3;
                cnt = 0;
            }
        }
        ans += (cnt + 2) / 3;
        return ans;
    }
}
