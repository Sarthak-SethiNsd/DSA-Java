import java.util.*;

public class L2053_Kth_Distinct_String_in_an_Array {
    // Using HashMap
    // Intuition: First count the frequency of each string in a HashMap.
    // Then traverse the array again in original order; decrement k for each string with count == 1.
    // When k reaches 0, return that string; otherwise return "".
    // Time Complexity: O(n * L) — two passes over n strings, hashing strings of average length L.
    // Space Complexity: O(n * L) — to store up to n distinct strings in the HashMap.
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                k--;
                if(k==0) return arr[i];
            }
        }
        return "";
    }
}
