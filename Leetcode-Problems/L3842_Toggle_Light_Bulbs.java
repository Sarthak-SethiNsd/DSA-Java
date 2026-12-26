import java.util.*;

public class L3842_Toggle_Light_Bulbs {
    // Using Frequency Array
    // Intuition: Each occurrence toggles the bulb's state. A bulb ends up ON if and only if
    // it is toggled an odd number of times. Since bulb numbers are in [1, 100], count them in
    // a fixed-size array and collect indices with odd counts in ascending order.
    // Time Complexity: O(n) — counting takes O(n) and scanning the fixed 101-element array takes O(1).
    // Space Complexity: O(1) — auxiliary space for the fixed-size arr[101] (excluding the output list).
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        for(int i=0;i<bulbs.size();i++){
            arr[bulbs.get(i)]++;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==1) ans.add(i);
        }
        return ans;
    }
}
