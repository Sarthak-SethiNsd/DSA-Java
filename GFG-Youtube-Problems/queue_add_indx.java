import java.util.*;
public class queue_add_indx {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        Scanner sc=new Scanner(System.in);
        int idx=sc.nextInt();
        int val=60;
        addAtIndex(q,idx,val);
        System.out.println(q);
        sc.close();
    }
    // T.C.=O(n) & A.S.=O(1) (rotates elements in-place)
    public static void addAtIndex(Queue<Integer> q, int idx, int val){
        if(idx<0 || idx>q.size()){ // base case: out of bounds
            System.out.println("Invalid index");
            return;
        }
        if(idx==q.size()){ // base case: insert at rear in O(1)
            q.add(val);
            return;
        }
        for(int i=0;i<idx;i++){
            q.add(q.remove());
        }
        q.add(val);
        // rotate remaining original elements behind the newly added value
        for(int i=0;i<q.size()-idx-1;i++){
            q.add(q.remove());
        }
    }
}
