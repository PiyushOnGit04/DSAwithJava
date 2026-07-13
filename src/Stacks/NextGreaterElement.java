package Stacks;
import java.util.Arrays;
import java.util.Stack;
public class NextGreaterElement {
    public static void main(String[] args) {
        int [] arr = {1, 8, 3, 5, 2, 1, 6};
        nextGreaterElements(arr);
    }
    public static void nextGreaterElements(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i >= 0; i--){

            while(!st.isEmpty() && arr[i] > st.peek()){
                st.pop();
            }
            if(st.isEmpty()){
                nge[i] = -1;
            }
            if(arr[i] < st.peek()){
                nge[i] = st.peek();
            }

            st.push(arr[i]);

        }
        System.out.println(Arrays.toString(nge));
    }
}
