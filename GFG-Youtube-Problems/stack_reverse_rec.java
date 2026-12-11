import java.util.*;
public class stack_reverse_rec {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        ReverseStackRec(st);
        System.out.println(st);
    }
    // T.C.=O(n^2) & A.S.=O(n) (recursion call stack)
    public static void ReverseStackRec(Stack<Integer>st){
        if(st.size()<=1) return;
        int top=st.pop();
        ReverseStackRec(st);
        PushAtBottom(st, top);
    }
    // T.C.=O(n) & A.S.=O(n) (recursion call stack)
    public static void PushAtBottom(Stack<Integer> st, int ele){
        if(st.size()==0){
            st.push(ele);
            return;
        }
        int top=st.pop();
        PushAtBottom(st,ele);
        st.push(top);
    }
}
