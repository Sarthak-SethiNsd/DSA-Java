import java.util.*;
public class queue_reverse {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        // T.C.=O(n) & A.S.=O(n) (uses auxiliary stack to reverse FIFO order)
        Stack<Integer> st=new Stack<>();
        while(q.size()>0){
            st.push(q.remove()); // move queue elements to stack (LIFO)
        }
        while(st.size()>0){
            q.add(st.pop()); // push back into queue in reversed order
        }
        System.out.println(q);
    }
}
