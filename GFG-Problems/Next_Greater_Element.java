import java.util.*;

public class Next_Greater_Element {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        int n=arr.length;
        int[] nge=new int[n];
        nge[n-1]=-1;
        Stack<Integer>st=new Stack<>();
        st.push(arr[n-1]);
        for(int i=n-2;i>=0;i--){
            int check=arr[i];
            while(st.size()>0 && check>=st.peek()) st.pop();
            if(st.size()==0){
                nge[i]=-1;
            }
            else{
                nge[i]=st.peek();
            }
            st.push(check);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int num : nge) {
            ans.add(num);
        }
        return ans;
    }
}
