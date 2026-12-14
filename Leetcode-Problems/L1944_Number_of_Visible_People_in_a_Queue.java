import java.util.*;

public class L1944_Number_of_Visible_People_in_a_Queue {
    // Using Monotonic Stack
    public int[] canSeePersonsCount(int[] heights) {
        Stack<Integer>st=new Stack<>();
        int n=heights.length;
        int[] ans=new int[n];
        st.push(heights[n-1]);
        ans[n-1]=0;
        for(int i=n-2;i>=0;i--){
            int cnt=0;
            while(st.size()>0 && heights[i]>=st.peek()){
                cnt++;
                st.pop();
            }
            if(st.size()==0) ans[i]=cnt;
            else ans[i]=cnt+1;
            st.push(heights[i]);
        }
        return ans;
    }
}
