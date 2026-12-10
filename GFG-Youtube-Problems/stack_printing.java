import java.util.*;
public class stack_printing {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st); // A.S.=O(n) & T.C.=O(n) this is built in but possible without extra space
        System.out.println(st.pop()); // in java pop has return type so it prints and then removes the element but in c++ it is void so it cannot print using pop()
    }
}
