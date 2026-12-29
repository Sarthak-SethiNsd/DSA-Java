import java.util.*;
public class queue_functions {
    public static void main(String[] args) {
        // Queue is an interface, so we use LinkedList for O(1) add at tail and O(1) remove at head without fixed capacity
        Queue<Integer> q=new LinkedList<>();
        q.add(10); // T.C.=O(1)
        q.add(20);
        q.add(30);
        System.out.println(q); // A.S.=O(n) & T.C.=O(n) built-in printing
        System.out.println(q.peek()); // T.C.=O(1), returns front element (null if queue is empty)
        q.remove(); // T.C.=O(1), removes front element (throws NoSuchElementException if empty)
        System.out.println(q.size()); // T.C.=O(1)
    }
}
