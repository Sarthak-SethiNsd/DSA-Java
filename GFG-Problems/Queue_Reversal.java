import java.util.*;

public class Queue_Reversal {
    /*
     * Approach: Stack-Based Queue Reversal
     * - If the queue has only one element, it is already reversed; return early.
     * - Dequeue all elements from the queue and push them onto a stack (LIFO reverses order).
     * - Pop all elements from the stack and enqueue them back into the queue.
     *
     * Time Complexity: O(n) - Each of the n elements is pushed and popped once.
     * Space Complexity: O(n) - Auxiliary stack stores all n elements.
     */
    public void reverseQueue(Queue<Integer> q) {
        if (q.size() == 1) return;

        Stack<Integer> st = new Stack<>();
        while (q.size() > 0) st.push(q.remove());
        while (st.size() > 0) q.add(st.pop());
    }
}
