public class L1961_Check_If_String_Is_a_Prefix_of_Array {
    // Using StringBuilder
    // Intuition: Greedily concatenate words from the start into a StringBuilder.
    // If its length exceeds s.length(), s cannot be formed as a prefix of words.
    // If the concatenated string equals s at any point, return true.
    // Time Complexity: O(n * w) worst case — where n = s.length() and w is the number of words appended before exceeding n (due to sb.toString() each iteration).
    // Space Complexity: O(n) — for the StringBuilder storing the prefix up to length n (plus the last appended word).
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++){
            sb.append(words[i]);
            if(sb.length()>s.length()) return false;
            if(sb.toString().equals(s)) return true;
        }
        return false;
    }
}
