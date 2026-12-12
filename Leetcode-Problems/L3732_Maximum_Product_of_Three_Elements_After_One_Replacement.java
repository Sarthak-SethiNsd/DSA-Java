public class L3732_Maximum_Product_of_Three_Elements_After_One_Replacement {
    // Using Greedy
    public long maxProduct(int[] nums) {
        long first = 0, second = 0;
        for (int num : nums) {
            long val = Math.abs((long) num);
            if (val >= first) {
                second = first;
                first = val;
            } else if (val > second) {
                second = val;
            }
        }
        return first * second * 100000;
    }
}
