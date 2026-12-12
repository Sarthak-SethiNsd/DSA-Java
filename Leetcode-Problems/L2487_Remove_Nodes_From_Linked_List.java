import java.util.*;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class L2487_Remove_Nodes_From_Linked_List {
    // Using Monotonic Stack
    public ListNode removeNodes(ListNode head) {
        Stack<ListNode>st=new Stack<>();
        ListNode temp=head;
        while(temp!=null){
            int value=temp.val;
            if(st.size()==0) st.push(temp);
            else if(value<=st.peek().val) st.push(temp);
            else{
                while(st.size()>0 && value>st.peek().val) st.pop();
                st.push(temp);
            }
            temp=temp.next;
        }
        ListNode t=null;
        while(st.size()>0){
            ListNode t1=st.peek();
            t1.next=t;
            t=t1;
            st.pop();
        }
        return t;
    }
}
