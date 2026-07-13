package Stacks;

import java.util.Stack;

public class ReverseStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        System.out.println("Before Reverse : "+st);
//        int [] arr = new int[4];
//        //putting stack values to array
//        for(int i = 0; i<4; i++){
//            arr[i] = st.pop();
//        }
////        for(int i = 0; i<4; i++){
////            System.out.println(arr[i]);
////        }
//        for(int i = 0; i<4; i++){
//            st.push(arr[i]);
//        }
//        System.out.println("After reverse : " +st);

        // RECURSIVE APPROACH

        reverseStack(st);

    }
    public static void reverseStack(Stack<Integer> st){
        if(st.isEmpty()) {
            return;
        }
        int top = st.pop();
        reverseStack(st);
        st.push(top);
        System.out.println(st);
    }
}
