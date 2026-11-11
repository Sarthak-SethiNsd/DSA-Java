public class L3789_Minimum_Cost_to_Acquire_Required_Items {
    // Using Cost Comparison and Mathematical Calculation
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long ans = (long) Math.min(need1, need2) * Math.min(costBoth, cost1 + cost2);
        if (need1 > need2) {
            ans += (long) (need1 - need2) * Math.min(cost1, costBoth);
        } else {
            ans += (long) (need2 - need1) * Math.min(cost2, costBoth);
        }
        return ans;
    }
}
