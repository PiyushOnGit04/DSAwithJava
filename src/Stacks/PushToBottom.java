package Stacks;

import java.util.Stack;

public class PushToBottom {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);     //bottom
        st.push(2);
        st.push(3);
        st.push(4);     //top
        System.out.println(st);
        System.out.println(st.peek());
//        pushAtBottom(st, 5);
//        System.out.println(st);
    }
   static void pushAtBottom(Stack<Integer> s, int num){
        if(s.isEmpty()) {
            s.push(num);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, num);
        s.push(top);
    }
}
