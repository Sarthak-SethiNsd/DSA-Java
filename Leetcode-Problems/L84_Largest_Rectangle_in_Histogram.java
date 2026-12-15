import java.util.*;

public class L84_Largest_Rectangle_in_Histogram {
    // Using Monotonic Stack (NSE + PSE)
    // Intuition: Treat each bar i as the shortest bar of a rectangle.
    // Find how far it can expand left (Previous Smaller Element) and right (Next Smaller Element).
    // Width = nse[i] - pse[i] - 1, Area = heights[i] * width.
    // Time Complexity: O(n) — each index is pushed and popped at most once in both passes.
    // Space Complexity: O(n) — for the stack, nse[], and pse[] arrays.
    public int largestRectangleArea(int[] heights) {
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
