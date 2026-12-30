import java.util.*;

public class Reverse_First_K_of_Queue {
    /*
     * Approach: Stack-Based Partial Reversal + Queue Rotation
     * - If the queue has fewer than k elements, return it unchanged.
     * - Dequeue the first k elements and push them onto a stack (reverses their order).
     * - Pop all k elements from the stack and enqueue them back at the rear.
     * - Rotate the remaining (n - k) elements from the front to the rear to restore
     *   their original relative order after the reversed k elements.
     *
     * Time Complexity: O(n) - Each of the n elements is moved a constant number of times.
     * Space Complexity: O(k) - Auxiliary stack stores the first k elements.
     */
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        if (q.size() < k) return q;

        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < k; i++) st.push(q.remove());
        for (int i = 0; i < k; i++) q.add(st.pop());
        for (int i = 0; i < q.size() - k; i++) q.add(q.remove());

        return q;
    }
}
