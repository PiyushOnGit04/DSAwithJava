package Stacks;

import java.util.ArrayList;
import java.util.Stack;

// FOR LAST HOW MANY CONSECUTIVE DAYS THE CURRENT STOCK PRICE IS THE HIGHEST
public class StockSpanProblem {
    public static void main(String[] args) {
        int[] stock = {100, 70, 60, 70, 45, 75, 80};


        System.out.println(calculateSpan(stock));
    }
    public static ArrayList<Integer> calculateSpan(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int[] span = new int[n];

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && arr[i] >= arr[st.peek()]) {
                st.pop();
            }

            if (st.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - st.peek();
            }
            st.push(i);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int s : span) {
            ans.add(s);
        }
        return ans;
    }

}
