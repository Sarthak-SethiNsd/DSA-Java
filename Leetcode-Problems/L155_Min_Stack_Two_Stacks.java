import java.util.*;

public class L155_Min_Stack_Two_Stacks {
    // Method 1: Using Two Stacks (Long)
    // Intuition: Maintain a main stack (st) for all values and an auxiliary min stack (mst)
    // where mst.peek() always stores the minimum element up to the current stack level.
    // On push, push the smaller of value and mst.peek() onto mst; on pop, pop both stacks.
    // Using Long internally avoids integer overflow (e.g., if extended to encoded values).
    // Time Complexity: O(1) — for push, pop, top, and getMin.
    // Space Complexity: O(n) — both stacks store n elements in total O(2n) = O(n).
    Stack<Long> st;
    Stack<Long> mst;

    public L155_Min_Stack_Two_Stacks() {
        st = new Stack<>();
        mst = new Stack<>();
    }

    public void push(int value) {
        long val = value;
        st.push(val);
        if (mst.size() == 0 || val < mst.peek()) mst.push(val);
        else mst.push(mst.peek());
    }

    public void pop() {
        st.pop();
        mst.pop();
    }

    public int top() {
        return st.peek().intValue();
    }

    public int getMin() {
        return mst.peek().intValue();
    }
}
