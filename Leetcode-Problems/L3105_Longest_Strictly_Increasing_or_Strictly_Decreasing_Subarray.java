public class L3105_Longest_Strictly_Increasing_or_Strictly_Decreasing_Subarray {
    // Using Single Pass and Two Counters
    public int longestMonotonicSubarray(int[] nums) {
        int inc = 1, dec = 1, ans = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                inc++;
                dec = 1;
            } else if (nums[i] < nums[i - 1]) {
                dec++;
                inc = 1;
            } else {
                inc = 1;
                dec = 1;
            }
            ans = Math.max(ans, Math.max(inc, dec));
        }
        return ans;
    }
}
