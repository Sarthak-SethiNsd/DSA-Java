public class L1796_Second_Largest_Digit_in_a_String {
    // Using Single Pass
    // Intuition: Track the largest (`max`) and second largest distinct (`second`) digits seen so far.
    // For each digit: if num > max, shift max down to second and update max;
    // else if num < max && num > second, update second.
    // Time Complexity: O(n) — single pass through the string.
    // Space Complexity: O(1) — only constant extra variables are used.
    public int secondHighest(String s) {
        int max=-1;
        int second=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>max){
                    second=max;
                    max=num;
                }
                else if(num<max && num>second){
                    second=num;
                }
            }
        }
        return second;
    }
}
