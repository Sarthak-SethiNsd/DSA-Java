import java.util.*;

public class Stock_Span_Problem {
    /*
     * Approach: Monotonic Decreasing Stack (Previous Greater Element)
     * - Maintain a stack of indices where stock prices are in strictly decreasing order.
     * - For each day i, pop indices from the stack while arr[i] >= arr[st.peek()],
     *   because those days are <= current price and can never block i or future days.
     * - If the stack becomes empty, no previous day had a higher price, so span = i + 1.
     *   Otherwise, the previous greater price is at st.peek(), so span = i - st.peek().
     * - Push index i onto the stack and convert the span array to an ArrayList.
     *
     * Time Complexity: O(n) - Each index is pushed and popped from the stack at most once.
     * Space Complexity: O(n) - Extra space for the stack and the span array/output list.
     */
    public ArrayList<Integer> calculateSpan(int[] arr) {
        int n = arr.length;
        int[] a = new int[n];
        a[0] = 1; // First day always has a span of 1

        Stack<Integer> st = new Stack<>();
        st.push(0);

        for (int i = 1; i < n; i++) {
            // Pop all previous days with price <= current day's price
            while (st.size() > 0 && arr[i] >= arr[st.peek()]) {
                st.pop();
            }
            // Distance to the nearest previous greater element (or i + 1 if none exists)
            a[i] = st.size() == 0 ? i + 1 : i - st.peek();
            st.push(i);
        }

        ArrayList<Integer> ans = new ArrayList<>();
        for (int num : a) {
            ans.add(num);
        }
        return ans;
    }
}
