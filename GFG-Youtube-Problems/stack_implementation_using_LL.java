class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
class MyStack{
    Node head;
    int len;
    int peek(){
        if(head==null) return -1;
        return head.val;
    }
    int pop(){
        if(head==null) return -1;
        int x=head.val;
        head=head.next;
        len--;
        return x;
    }
    void push(int ele){
        Node temp=new Node(ele);
        if(len==0) head=temp;
        else{
            temp.next=head;
            head=temp;
        }
        len++;
    }
    int size(){
        return len;
    }
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class stack_implementation_using_LL {
    public static void main(String[] args) {
        MyStack st=new MyStack();
        System.out.println(st.peek()+" "+st.pop()+" "+st.size()); // base case: empty stack
        st.display();
        st.push(10); // base case: single element
        st.display();
        System.out.println(st.pop()+" "+st.size());
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.display();
        System.out.println("Size: "+st.size()+", Peek: "+st.peek());
        System.out.println("Popped: "+st.pop()+", Size: "+st.size());
        st.display();
    }
}
