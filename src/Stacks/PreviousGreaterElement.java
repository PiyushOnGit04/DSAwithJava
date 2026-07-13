package Stacks;

import java.util.Arrays;
import java.util.Stack;

public class PreviousGreaterElement {
    public static void main(String[] args) {
        int[] arr = {10, 4 ,4, 90, 120, 90, 10};
        System.out.println(Arrays.toString(previousGreater(arr)));

        int xor = 0;
        for(int ele : arr){
            xor = ele ^ xor;
        }
        System.out.println(xor);
    }
    public static int[] previousGreater(int[] prices){
        int[] ans = new int[prices.length];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < prices.length; i++){
            while(!st.isEmpty() && prices[i] >= prices[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i] = i+1;
            }
            else{
                ans[i] = i-st.peek();
            }
            st.push(i);
        }
        return ans;
    }
}
