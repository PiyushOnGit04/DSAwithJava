package Stacks;
import java.util.Stack;
public class MinimumParanthesesToAdd {
    public static void main(String[] args) {
        String str = ")(";
        System.out.println(minAddToMakeValid(str));
    }
    public static int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch=='}' && st.peek() == '{') st.pop();
            else if(ch==')' && st.peek() == '(') st.pop();
            else if(ch==']' && st.peek() == '[') st.pop();
            else st.push(ch);
        }
        return st.size();
    }
}
