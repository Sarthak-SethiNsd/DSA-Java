import java.util.*;

public class L2295_Replace_Elements_in_an_Array {
    // Using HashMap
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] op : operations) {
            int index = map.get(op[0]);
            nums[index] = op[1];
            map.remove(op[0]);
            map.put(op[1], index);
        }
        return nums;
    }
}
