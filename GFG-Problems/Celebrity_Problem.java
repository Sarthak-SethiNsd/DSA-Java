import java.util.*;

public class Celebrity_Problem {
    /*
     * Approach: Stack-Based Elimination + Verification
     * - Push all n people (indices 0 to n-1) onto a stack.
     * - While more than one candidate remains, pop two people (a and b) and eliminate
     *   anyone who knows the other or is not known by the other:
     *   - If a knows b (arr[a][b] == 1), a cannot be a celebrity; else b cannot be one.
     *   - If b knows a (arr[b][a] == 1), b cannot be a celebrity; else a cannot be one.
     * - Push back any surviving candidate.
     * - If the stack is empty, no celebrity exists (-1). Otherwise, verify the single
     *   remaining candidate knows no one (arr[ele][i] == 0) and is known by everyone
     *   else (arr[i][ele] == 1).
     *
     * Time Complexity: O(n) - Each comparison eliminates at least one candidate, and
     *                  the final verification pass takes O(n).
     * Space Complexity: O(n) - Stack stores up to n candidate indices.
     */
    public int celebrity(int arr[][]) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            st.push(i);
        }

        while (st.size() > 1) {
            int a = st.pop();
            int b = st.pop();
            boolean atrue = true, btrue = true;
            if (arr[a][b] == 1) atrue = false;
            else btrue = false;
            if (arr[b][a] == 1) btrue = false;
            else atrue = false;
            if (atrue) st.push(a);
            if (btrue) st.push(b);
        }

        if (st.size() == 0) return -1;
        else {
            int ele = st.pop();
            for (int i = 0; i < n; i++) {
                if (i == ele) continue;
                if (arr[ele][i] == 1) return -1;
                if (arr[i][ele] == 0) return -1;
            }
            return ele;
        }
    }
}
