package Stacks;
import java.util.Arrays;
import java.util.Stack;
public class NextSmallerElement {
    public static void main(String[] args) {
        int [] arr = {1, 8, 3, 5, 2, 1, 6};
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(nextSmallerElement(arr)));
    }
    public static int[] nextSmallerElement(int [] arr){
        int n = arr.length;
        int[] nse = new int[n];

        Stack<Integer> st = new Stack();
        for(int i = n-1; i >= 0; i--){
            while(!st.isEmpty() && arr[i] <= st.peek()){
                st.pop();
            }
            if(st.isEmpty()){
                nse[i] = -1;
            }
            else{
                nse[i] = st.peek();
            }

            st.push(arr[i]);
        }
        return nse;
    }
}
