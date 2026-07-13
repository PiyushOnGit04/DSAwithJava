package Stacks;

import java.util.Stack;

public class ReverseStackRecursive {
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);
        reverseStack(st);
        System.out.println(st);
    }
    static void reverseStack(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
       int top = s.pop();

        reverseStack(s);
        pushToBottom(s, top);
    }
    static void pushToBottom(Stack<Integer> s, int num){
        if(s.isEmpty()){
            s.push(num);
            return;
        }
        int top = s.pop();
        pushToBottom(s, num);
        s.push(top);
    }
}
