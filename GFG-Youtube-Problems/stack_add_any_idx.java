import java.util.*;
public class stack_add_any_idx {
    public static void main(String[] args) {
        Stack<Integer>st1=new Stack<>();
        Stack<Integer>st2=new Stack<>();
        st1.push(10);
        st1.push(20);
        st1.push(30);
        st1.push(40);
        st1.push(50);
        int idx=2; // 0- based indexing 
        int value=60;
        while(st1.size()>idx){  
            st2.push(st1.pop());
        }
        st1.push(value);
        while(st2.size()>0){
            st1.push(st2.pop());
        }
        System.out.println(st1);
    }
}
