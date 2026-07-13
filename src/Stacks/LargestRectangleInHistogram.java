package Stacks;

import java.util.Arrays;
import java.util.Stack;

public class LargestRectangleInHistogram {
    public static void main(String[] args) {
        // given is an array of heights of histogram bars

    }
    public static int LargestRectangleArea(int [] arr){
        int n = arr.length;
        int [] pse = previousSmallestElements(arr);
        int [] nse = nextSmallerElement(arr);
        int maxArea = 0;
        for(int i = 0; i < n; i++){
             
        }
        return 3;
    }
    public static int[] previousSmallestElements(int[] arr){
        int n = arr.length;
        int[] pse = new int[n];
        java.util.Stack<Integer> st = new Stack<>();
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
        return pse;
    }
    public static int[] nextSmallerElement(int[] arr){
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

