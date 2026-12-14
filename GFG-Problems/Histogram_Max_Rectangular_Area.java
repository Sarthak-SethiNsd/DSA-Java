import java.util.*;

public class Histogram_Max_Rectangular_Area {
    /*
     * Approach: Monotonic Increasing Stack (Next Smaller Element & Previous Smaller Element)
     * - For each bar i, the largest rectangle with height arr[i] extends between its
     *   Previous Smaller Element (pse[i]) and Next Smaller Element (nse[i]).
     * - Pass 1 (right to left): compute nse[i] (or n if no smaller bar exists to the right).
     * - Pass 2 (left to right): compute pse[i] (or -1 if no smaller bar exists to the left).
     * - For each bar i, width = nse[i] - pse[i] - 1, area = arr[i] * width; track maxArea.
     *
     * Time Complexity: O(n) - Each index is pushed and popped at most once in each pass.
     * Space Complexity: O(n) - Extra space for the stack, nse[], and pse[] arrays.
     */
    public static int getMaxArea(int arr[]) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        // Next Smaller Element (right boundary)
        int[] nse = new int[n];
        nse[n - 1] = n;
        st.push(n - 1);
        for (int i = n - 2; i >= 0; i--) {
            while (st.size() > 0 && arr[i] <= arr[st.peek()]) st.pop();
            if (st.size() == 0) nse[i] = n;
            else nse[i] = st.peek();
            st.push(i);
        }

        // Clear stack before computing Previous Smaller Element
        while (st.size() > 0) st.pop();

        // Previous Smaller Element (left boundary)
        int[] pse = new int[n];
        pse[0] = -1;
        st.push(0);
        for (int i = 1; i < n; i++) {
            while (st.size() > 0 && arr[i] <= arr[st.peek()]) st.pop();
            if (st.size() == 0) pse[i] = -1;
            else pse[i] = st.peek();
            st.push(i);
        }

        // Compute maximum rectangular area across all bars
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int area = arr[i] * (nse[i] - pse[i] - 1);
            maxArea = Math.max(area, maxArea);
        }
        return maxArea;
    }
}
