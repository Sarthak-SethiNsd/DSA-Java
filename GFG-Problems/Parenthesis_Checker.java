import java.util.*;

public class Parenthesis_Checker {
    public boolean isBalanced(String s) {
        // code here
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }
            else {
                if(st.isEmpty()) return false;
                char top = st.pop();
                if(ch == ')' && top != '(' || ch == '}' && top != '{' || ch == ']' && top != '[') {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}
