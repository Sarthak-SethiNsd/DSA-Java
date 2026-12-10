import java.util.*;
public class stack_remove_any_idx {
    public static void main(String[] args) {
        Stack<Integer>st1=new Stack<>();
        Stack<Integer>st2=new Stack<>();
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);
        st1.push(50);
        int idx=2; // 0- based indexing 
        while(st1.size()>idx+1){  
            st2.push(st1.pop());
        }
        System.out.println(st1.pop()); // removed element
        while(st2.size()>0){
            st1.push(st2.pop());
        }
    }
}
