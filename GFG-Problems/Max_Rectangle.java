import java.util.*;

public class Max_Rectangle {
    /*
     * Approach: Row-by-Row Histogram Compression + Largest Rectangle in Histogram
     * - Treat each row i as the base of a histogram: maintain an array arr[] of size m
     *   storing consecutive 1s heights ending at row i (increment if mat[i][j] == 1, reset to 0 if 0).
     * - For each row, compute the maximum rectangular area in the current histogram using
     *   Next Smaller Element (nse) and Previous Smaller Element (pse) via a monotonic stack.
     * - Track the global maximum area across all rows.
     *
     * Time Complexity: O(n * m) - For each of the n rows, building heights and getMaxArea each take O(m).
     * Space Complexity: O(m) - Auxiliary space for heights arr[], nse[], pse[], and the stack.
     */
    public int maxArea(int mat[][]) {
        int n = mat.length;
        int m = mat[0].length;
        int[] arr = new int[m];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            // Update histogram heights for row i
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 1) arr[j]++;
                else arr[j] = 0;
            }
            maxArea = Math.max(maxArea, getMaxArea(arr));
        }
        return maxArea;
    }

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

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int area = arr[i] * (nse[i] - pse[i] - 1);
            maxArea = Math.max(area, maxArea);
        }
        return maxArea;
    }
}
