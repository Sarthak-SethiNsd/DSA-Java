import java.util.*;

public class L682_Baseball_Game {
    // Using Stack
    public int calPoints(String[] operations) {
        int n=operations.length;
        Stack<Integer>st =new Stack<>();
        for(int i=0;i<n;i++){
            String s=operations[i];
            if(s.equals("C")) st.pop();
            else if(s.equals("D")) st.push(2*st.peek());
            else if(s.equals("+")){
                int a=st.pop();
                int b=st.pop();
                st.push(b);
                st.push(a);
                st.push(a+b);
            }
            else st.push(Integer.parseInt(s));
        }
        int sum=0;
        while(st.size()>0){
            sum+=st.pop();
        }
        return sum;
    }
}
