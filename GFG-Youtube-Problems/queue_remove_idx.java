import java.util.*;
public class queue_remove_idx {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        Scanner sc=new Scanner(System.in);
        int idx=sc.nextInt();
        System.out.println(removeAtIndex(q,idx));
        System.out.println(q);
        sc.close();
    }
    // T.C.=O(n) & A.S.=O(1) (rotates elements in-place and restores original order)
    public static int removeAtIndex(Queue<Integer> q, int idx){
        if(idx<0 || idx>=q.size()){ // base case: out of bounds
            System.out.println("Invalid index");
            return -1;
        }
        if(idx==0) return q.remove(); // base case: remove front element in O(1)
        for(int i=0;i<idx;i++){
            q.add(q.remove());
        }
        int val=q.remove();
        // rotate remaining elements after idx to restore original queue order
        for(int i=0;i<q.size()-idx;i++){
            q.add(q.remove());
        }
        return val;
    }
}
