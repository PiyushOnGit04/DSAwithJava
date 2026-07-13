package PRACTICE;

import java.util.Stack;

public class PushAtBottom {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(3);
        st.push(8);
        System.out.println(st);
        pushToBottom(st, 6);
        System.out.println(st);
    }
    public static void pushToBottom(Stack<Integer> st , int num){
        Stack<Integer> s = new Stack<>();
        while(!st.isEmpty()){
            s.push(st.pop());
        }
        st.push(num);
        while(!s.isEmpty()){
            st.push(s.pop());
        }
    }
}
