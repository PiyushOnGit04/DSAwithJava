package PRACTICE;

import java.util.Arrays;
import java.util.Stack;

public class STringBuildertest {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,3};
        System.out.println(Arrays.toString(nextGreaterElement(arr)));
        int j = 5;
        int i = 7;
        System.out.println(i%j);
    }

        public static int[] nextGreaterElement(int[] nums) {
            Stack<Integer> st = new Stack<>();
            int[] ntgtr = new int[nums.length];
            for (int i = nums.length-1; i >= 0; i--) {
                while (!st.isEmpty() && nums[i] >= st.peek()) {
                    st.pop();
                }
                if(st.isEmpty()){
                    ntgtr[i] = -1;
                }
                else { ntgtr[i] = st.peek(); }

                st.push(nums[i]);
            }
            return ntgtr;
        }
    }
