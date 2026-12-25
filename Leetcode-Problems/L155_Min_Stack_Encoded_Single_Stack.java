import java.util.*;

public class L155_Min_Stack_Encoded_Single_Stack {
    // Method 2: Using a Single Stack with Encoded Values (Long)
    // Intuition: Track the current minimum in a variable `min`.
    // When pushing a value `val < min`, store the encoded marker `val + (val - min)` (< val),
    // and update `min = val`. Because the stored marker is strictly less than the new `min`,
    // we can detect it on pop/top:
    //   - On pop(): recover the previous minimum via `min + (min - st.peek())`.
    //   - On top(): the actual top value is `min` itself.
    // Using Long prevents overflow during the `val + (val - min)` calculation.
    // Time Complexity: O(1) — for push, pop, top, and getMin.
    // Space Complexity: O(n) — uses only a single stack (no auxiliary min stack).
    Stack<Long> st;
    Long min;

    public L155_Min_Stack_Encoded_Single_Stack() {
        st = new Stack<>();
        min = Long.MAX_VALUE;
    }

    public void push(int value) {
        long val = value;
        if (st.size() == 0) min = val;
        if (val >= min) st.push(val);
        else {
            st.push(val + (val - min));
            min = val;
        }
    }

    public void pop() {
        if (st.peek() < min) min = min + (min - st.peek());
        st.pop();
    }

    public int top() {
        if (st.peek() < min) return (int)(long)min;
        return (int)(long)st.peek();
    }

    public int getMin() {
        return (int)(long)min;
    }
}
