import java.util.*;
public class stack_underflow {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>(); // 0 initial elements
        System.out.println(st.peek()); // as no. of elements is zero it gives empty stack exception (stack underflow)
        st.pop(); // as no. of elements is zero it gives empty stack exception (stack underflow)
    }
}
