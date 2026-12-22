import java.util.*;

public class L3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters {
    // Using Frequency Counting and Sorting (Greedy)
    // Intuition: To keep at most k distinct characters with minimum deletions,
    // greedily remove all occurrences of the least frequent characters first until at most k remain.
    // Time Complexity: O(n) — counting takes O(n), and sorting/removing at most 26 frequencies takes O(1).
    // Space Complexity: O(1) — freq[] has fixed size 26 and list stores at most 26 entries.
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<26;i++){
            if(freq[i]>0) list.add(freq[i]);
        }
        Collections.sort(list);
        int ans=0;
        while(list.size()>k){
            ans+=list.get(0);
            list.remove(0);
        }
        return ans;
    }
}
