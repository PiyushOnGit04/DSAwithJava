package Stacks;
import java.util.Stack;
public class TraverseStack {
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        Stack<Integer> st2 = new Stack<>();

        while(st.size()>0){
            int top = st.pop();
            System.out.println(top);
            st2.push(top);
        }
    }
}
