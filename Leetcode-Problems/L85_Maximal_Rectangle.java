import java.util.*;

public class L85_Maximal_Rectangle {
    // Using Monotonic Stack (Histogram per Row)
    // Intuition: Treat each row as the base of a histogram of consecutive '1's above it.
    // For each row, increment height arr[j] if matrix[i][j] == '1', otherwise reset to 0.
    // Then compute the largest rectangle in that histogram using NSE and PSE (LeetCode 84).
    // Time Complexity: O(n * m) — for each of the n rows, updating arr and finding max histogram area takes O(m).
    // Space Complexity: O(m) — for the heights array arr[], stack, nse[], and pse[] of size m.
    public int maximalRectangle(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[] arr=new int[m];
        int maxArea=0;
        for(int i=0;i<n;i++){
            // Build histogram heights up to row i
            for(int j=0;j<m;j++){
                if(matrix[i][j]=='1') arr[j]++;
                else arr[j]=0;
            }
            maxArea=Math.max(maxArea,largestRectangleArea(arr));
        }
        return maxArea;
    }

    // Helper: Largest Rectangle in Histogram using NSE + PSE
    public static int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer> st=new Stack<>();

        // Next Smaller Element (to the right); default is n if none exists
        int[] nse=new int[n];
        nse[n-1]=n;
        st.push(n-1);
        for(int i=n-2;i>=0;i--){
            while(st.size()>0 && heights[i]<=heights[st.peek()]) st.pop();
            if(st.size()==0) nse[i]=n;
            else nse[i]=st.peek();
            st.push(i);
        }

        while(st.size()>0) st.pop();

        // Previous Smaller Element (to the left); default is -1 if none exists
        int[] pse=new int[n];
        pse[0]=-1;
        st.push(0);
        for(int i=1;i<n;i++){
            while(st.size()>0 && heights[i]<=heights[st.peek()]) st.pop();
            if(st.size()==0) pse[i]=-1;
            else pse[i]=st.peek();
            st.push(i);
        }

        // Compute max area using each bar as the limiting height
        int maxArea=0;
        for(int i=0;i<n;i++){
            int area=heights[i]*(nse[i]-pse[i]-1);
            maxArea=Math.max(area,maxArea);
        }
        return maxArea;
    }
}
