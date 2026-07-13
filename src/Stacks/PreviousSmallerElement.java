package Stacks;
import java.util.Arrays;
import java.util.Stack;
public class PreviousSmallerElement {
    public static void main(String[] args) {
        int[] arr = {3,5,7,2,1,8,4};
        int n = arr.length;
        // {-1, 3, 5, -1, -1, 1, 1}
        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();
        st.push(arr[0]);
        pse[0] = -1;
        for(int i = 1; i<n; i++){
            while(!st.isEmpty() && st.peek() > arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                pse[i] = -1;
            }
            else{
                pse[i] = st.peek();
            }
            st.push(arr[i]);
        }
        System.out.println(Arrays.toString(pse));
    }
}
