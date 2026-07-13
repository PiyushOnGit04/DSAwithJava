package Stacks;

import java.util.EmptyStackException;
import java.util.Stack;

public class Stacksbasics {
    public static void main(String[] args) {
        Stack<String> st = new Stack<>();
        st.push("Array");
        st.push("Stack");
        st.push("LinkedList");
        st.push("Trees");
        System.out.println(st);
        for(int i = 0; i<=3; i++){
            System.out.println(st.get(i));
        }

        Stack<Integer> nums = new Stack<>();
        nums.push(20);
        nums.push(60);
        nums.push(10);
        nums.push(30);
        nums.push(70);

        System.out.println(nums);
//        int a = st.remove(2);
        System.out.println(); // concerned line
    }
}
