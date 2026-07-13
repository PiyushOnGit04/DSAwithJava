package Stacks;
import java.util.Arrays;
import java.util.Stack;

public class VisiblePeopleInQueue {

    public static void main(String[] args) {
        int[] hts = {10, 6, 8, 5, 11, 9};
        visiblePeople(hts);
    }

    public static void visiblePeople(int[] heights) {

        int n = heights.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {

            int count = 0;

            // Pop all shorter people
            while (!st.isEmpty() && heights[i] > st.peek()) {
                st.pop();
                count++;
            }

            // If someone remains, first taller person is also visible
            if (!st.isEmpty()) {
                count++;
            }

            ans[i] = count;
            st.push(heights[i]);
        }

        System.out.println(Arrays.toString(ans));
    }
}
