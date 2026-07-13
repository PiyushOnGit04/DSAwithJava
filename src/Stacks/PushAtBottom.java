package Stacks;
import java.util.*;
import java.util.Stack;
public class PushAtBottom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        st.push(12);
        st.push(2);
        st.push(43);
        st.push(11);
        st.push(94);

        System.out.println(st);

        pushAtBottom(st, 74);
        System.out.println(st);
//        System.out.println("Enter index : ");
//        int idx = sc.nextInt();
//        System.out.println("Enter number to insert : ");
//        int num = sc.nextInt();
//
//        Stack<Integer> st2 = new Stack<>();
//        while(st.size()>idx){
//            st2.push(st.pop());
//        }
//        st.push(num);
//        while(st2.size()>0){
//            st.push(st2.pop());
//        }
//        System.out.println(st);
    }
    public static void pushAtBottom(Stack<Integer> st, int val){
        if(st.isEmpty()) {
            st.push(val);
            return;
        }
        int top = st.pop();
        pushAtBottom(st, val);
        st.push(top);
    }

}
