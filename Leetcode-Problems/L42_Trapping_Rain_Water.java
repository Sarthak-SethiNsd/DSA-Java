import java.util.*;

public class L42_Trapping_Rain_Water {
    // Using Monotonic Stack
    // Intuition: Maintain a decreasing stack of bar indices.
    // Whenever the current bar `i` is taller than `st.peek()`, pop `mid` as the valley floor.
    // If a left boundary `left = st.peek()` still exists, water trapped horizontally above `mid`
    // is `(min(height[left], height[i]) - height[mid]) * (i - left - 1)`.
    // Time Complexity: O(n) — each index is pushed and popped from the stack at most once.
    // Space Complexity: O(n) — for the stack in the worst case.
    public int trap(int[] height) {
        int n=height.length;
        Stack<Integer> st=new Stack<>();
        int water=0;
        for(int i=0;i<n;i++){
            while(st.size()>0 && height[i]>height[st.peek()]){
                int mid=st.pop();
                if(st.size()==0) break;
                int left=st.peek();
                int h=Math.min(height[left],height[i])-height[mid];
                int w=i-left-1;
                water+=h*w;
            }
            st.push(i);
        }
        return water;
    }
}
